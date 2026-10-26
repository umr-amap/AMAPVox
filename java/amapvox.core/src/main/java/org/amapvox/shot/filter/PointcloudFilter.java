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
package org.amapvox.shot.filter;

import org.amapvox.commons.math.util.MatrixUtility;
import org.amapvox.commons.spds.Octree;
import org.amapvox.commons.util.filter.Filter;
import org.amapvox.commons.util.io.file.CSVFile;
import org.amapvox.commons.Util;
import javax.vecmath.Matrix4d;
import javax.vecmath.Point3d;
import org.amapvox.shot.Echo;
import org.apache.log4j.Logger;

/**
 *
 * @author Julien Heurtebize (julienhtbe@gmail.com)
 */
public class PointcloudFilter implements Filter<Echo> {

    private final CSVFile pointcloudFile;
    private final float pointcloudErrorMargin;
    private final Behavior behavior;
    private final boolean retain;
    private final Matrix4d vop;
    private Octree octree;
    private final boolean applyVOPMatrix;
    //
     private final static Logger LOGGER = Logger.getLogger(PointcloudFilter.class);

    public PointcloudFilter(CSVFile pointcloudFile, float pointcloudErrorMargin, Behavior behavior, Matrix4d vop) {
        this.pointcloudFile = pointcloudFile;
        this.pointcloudErrorMargin = pointcloudErrorMargin;
        this.behavior = behavior;
        retain = behavior.equals(Behavior.RETAIN);
        this.vop = vop;
        Matrix4d identidy = MatrixUtility.identity4d();
        applyVOPMatrix = !identidy.equals(vop);
    }

    public CSVFile getPointcloudFile() {
        return pointcloudFile;
    }

    public float getPointcloudErrorMargin() {
        return pointcloudErrorMargin;
    }

    public Behavior behavior() {
        return behavior;
    }
    
    public boolean isApplyVOPMatrix() {
        return applyVOPMatrix;
    }

    @Override
    public void init() throws Exception {
        LOGGER.info("Loading point cloud filter " + pointcloudFile.getAbsolutePath());
        octree = Util.loadOctree(pointcloudFile, vop);
    }

    @Override
    public boolean accept(Echo echo) throws Exception {

        Point3d location = new Point3d(
                echo.getLocation().x,
                echo.getLocation().y,
                echo.getLocation().z);

        boolean inside = octree.isPointBelongsToPointcloud(location, pointcloudErrorMargin, Octree.INCREMENTAL_SEARCH);
        return retain ? inside : !inside;
    }
}
