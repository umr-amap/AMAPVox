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

import org.amapvox.commons.raster.asc.Raster;
import org.amapvox.commons.Voxel;
import javax.vecmath.Point3d;
import javax.vecmath.Point3i;

/**
 *
 * @author pverley
 */
public class VoxelSpace {

    private final Point3i dim;
    private final Point3d min, voxelSize;
    private final Raster dtm;
    private final Voxel[] voxels;

    public VoxelSpace(Point3i dim, Point3d min, Point3d voxelSize, Raster dtm) {

        this.dim = dim;
        this.min = min;
        this.voxelSize = voxelSize;
        this.dtm = dtm;
        // initialize voxel space
        voxels = new Voxel[dim.x * dim.y * dim.z];
    }

    private Voxel initVoxel(int i, int j, int k) {

        Voxel voxel = new Voxel(i, j, k);
        voxel.groundDistance = (float) computeGroundDistance(i, j, k);
        return voxel;
    }

    public Voxel getVoxel(int i, int j, int k, boolean create) {

        int index = i + (j + k * dim.y) * dim.x;
        synchronized (voxels) {
            if (null == voxels[index] && create) {
                voxels[index] = initVoxel(i, j, k);
            }
        }
        return voxels[index];

    }

    public Voxel getVoxel(int i, int j, int k) {
        return getVoxel(i, j, k, true);
    }
    
    public Voxel getVoxel(int index) {
        return voxels[index];
    }
    
    private double computeGroundDistance(int i, int j, int k) {

        Point3d position = getPosition(new Point3i(i, j, k));

        if (null != dtm) {
            float dtmHeightXY = dtm.getSimpleHeight((float) position.x, (float) position.y);
            return (Float.isNaN(dtmHeightXY)
                    ? position.z
                    : position.z - dtmHeightXY);
        } else {
            return position.z - min.z;
        }
    }

    /**
     * Get position of the center of a voxel
     *
     * @param vcoord, voxel coordinate
     * @return
     */
    public Point3d getPosition(Point3i vcoord) {

        double posX = min.x + (voxelSize.x / 2.0d) + (vcoord.x * voxelSize.x);
        double posY = min.y + (voxelSize.y / 2.0d) + (vcoord.y * voxelSize.y);
        double posZ = min.z + (voxelSize.z / 2.0d) + (vcoord.z * voxelSize.z);

        return new Point3d(posX, posY, posZ);
    }

}
