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
package org.amapvox.voxelisation.las;

import org.amapvox.voxelisation.AbstractVoxelization;
import org.amapvox.commons.math.util.MatrixUtility;
import org.amapvox.voxelisation.VoxelizationTask;
import org.amapvox.voxelisation.VoxelizationCfg;
import javax.vecmath.Matrix4d;

/**
 *
 * @author pverley
 */
public class LasVoxelization extends AbstractVoxelization {

    public LasVoxelization(VoxelizationTask task, VoxelizationCfg cfg, int iscan) {
        super(task, cfg, iscan);
    }

    @Override
    public String getName() {
        return "Voxelisation (LAS/LAZ)";
    }

    @Override
    public Object call() throws Exception {

        // vop matrix
        Matrix4d vop = cfg.isUseVopMatrix()
                ? new Matrix4d(cfg.getVopMatrix())
                : MatrixUtility.identity4d();

        // LAS shot builder
        double lasTimeMin = cfg.isTimeRangeEnabled() ? cfg.getLasTimeMin() : 0.d;
        double lasTimeMax = cfg.isTimeRangeEnabled() ? cfg.getLasTimeMax() : Double.MAX_VALUE;
        LasShotExtractor lasShotExtractor = new LasShotExtractor(
                cfg.getTrajectoryFile(), cfg.getScannerPosition(),
                getLidarScan().getFile(), vop,
                cfg.isEchoConsistencyCheckEnabled(), cfg.isEchoConsistencyWarningEnabled(),
                cfg.isCollinearityCheckEnabled(), cfg.isCollinearityWarningEnabled(),
                cfg.getCollinearityMaxDeviation(),
                lasTimeMin, lasTimeMax,
                cfg.getRelativeEchoWeightVariable());

        // add listener to monitor progress of the ALS shot builder
        lasShotExtractor.addProcessingListener(parent);
        // initializes the ALS shot builder
        lasShotExtractor.init();

        // voxelisation
        voxelization.voxelization(lasShotExtractor.iterator(), lasShotExtractor.getNShot());
        return null;
    }
}
