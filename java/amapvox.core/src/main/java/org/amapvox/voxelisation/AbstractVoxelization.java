/**
 * AMAPVox LiDAR voxelization software for ecological and forestry applications.
 * 
 * Website: https://amapvox.org
 * Contact: contact@amapvox.org
 *
 * Copyright (C) IRD (Institut de Recherche pour le Développement), 2015-present,
 * licensed under the EUPL-1.2-or-later.
 *
 * Contributors (alphabetical):
 *   Cécile ANTIN, Yuchen BAI, Nicolas BARBIER, Rémi CRESSON, Jean DAUZAT,
 *   Jean-Baptiste DURAND, Julien HEURTEBIZE, Pol KENNEL, Claudia LAVALLEY,
 *   Olivier MARTIN, François PIMONT, Philippe VERLEY (lead developer),
 *   Grégoire VINCENT (lead scientist)
 *
  * Description:
 *   AMAPVox is an open-source platform to extract ecologically meaningful
 *   information from LiDAR point clouds, particularly in tropical forests.
 *   Features include voxel grid generation, vegetation filtering, LiDAR beam
 *   propagation simulation, and estimation of ecological variables (e.g., PAD,
 *   LAI). Supports terrestrial, aerial, and UAV-based LiDAR data.
 * 
 * License: 
 *   https://interoperable-europe.ec.europa.eu/collection/eupl/eupl-text-eupl-12 
 */
package org.amapvox.voxelisation;

import org.amapvox.commons.math.util.MatrixUtility;
import org.amapvox.commons.util.CallableTask;
import org.amapvox.commons.util.filter.Filter;
import org.amapvox.lidar.commons.LidarScan;
import javax.vecmath.Matrix4d;
import org.amapvox.shot.filter.DigitalTerrainModelFilter;
import org.amapvox.shot.filter.EchoRankFilter;

/**
 *
 * @author calcul
 */
public abstract class AbstractVoxelization extends CallableTask<Object> {

    protected final VoxelizationTask parent;
    protected VoxelizationCfg cfg;
    protected Voxelization voxelization;
    protected Matrix4d transformation;
    private final int iscan;
    private String logHeader;

    abstract public String getName();

    public AbstractVoxelization(VoxelizationTask task, VoxelizationCfg cfg, int iscan) {
        this.parent = task;
        this.cfg = cfg;
        this.iscan = iscan;
        logHeader = "[Voxelisation]";
    }

    public LidarScan getLidarScan() {
        return cfg.getLidarScans().get(iscan);
    }

    public String logHeader() {
        return logHeader;
    }

    protected void init() throws Exception {

        int nscan = cfg.getLidarScans().size();
        logHeader = "[Voxelisation " + (iscan + 1) + "/" + nscan + "]";

        // Transformation matrices
        Matrix4d vop = cfg.isUseVopMatrix()
                ? new Matrix4d(cfg.getVopMatrix())
                : MatrixUtility.identity4d();
        
        Matrix4d pop = new Matrix4d(cfg.getPopMatrix());

        Matrix4d sop = getLidarScan().getMatrix();

        // multiply vop by pop
        transformation = new Matrix4d(vop);
        transformation.mul(pop);
        // multiply vop.pop by sop
        transformation.mul(sop);

        // echo weight by file
        cfg.setLidarScan(getLidarScan());

        for (Filter filter : cfg.getEchoFilters()) {
            // echo rank filter by file
            if (filter instanceof EchoRankFilter echoRankFilter) {
                echoRankFilter.setScanName(getLidarScan().getFile().getName());
            }
            // dtm filter
            if (filter instanceof DigitalTerrainModelFilter digitalTerrainModelFilter) {
                digitalTerrainModelFilter.setDTM(parent.getDTM());
            }
        }

        voxelization = new Voxelization(cfg, logHeader, parent.getDTM(),
                parent.getVoxelSpace(), parent.getPathLengthOutput());
        voxelization.addProcessingListener(parent);
    }

    void setCancelled(boolean cancelled) {
        // propagate cancellation to Voxelization.java
        voxelization.setCancelled(cancelled);
    }
}
