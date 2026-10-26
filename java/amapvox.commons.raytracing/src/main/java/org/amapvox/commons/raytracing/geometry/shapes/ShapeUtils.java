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
package org.amapvox.commons.raytracing.geometry.shapes;

import javax.vecmath.Point3d;

/**
 * Common operations on shapes
 *
 * @author Cresson, Nov. 2012
 *
 */
public class ShapeUtils {

    /**
     * Create a rectangle box, aligned in XYZ axis (like a boundingbox)
     *
     * @param min inferior point coordinates
     * @param max superior point coordinates
     * @param margin	margin
     * @param culling	culling
     * @return rectangular volumic shape
     */
    public static ConvexMesh createRectangleBox(Point3d min, Point3d max, double margin, boolean culling) {

        // Walls
        double[] x = {max.x - margin, min.x + margin};
        double[] y = {max.y - margin, min.y + margin};
        double[] z = {max.z - margin, min.z + margin};

        // Get 8 corners of the bbox
        Point3d[] bboxPoint = new Point3d[8];
        for (int i = 0; i < 8; i++) {
            bboxPoint[i] = new Point3d(
                    x[i % 2],
                    y[((i - i % 2) / 2) % 2],
                    z[((i - i % 4) / 4) % 2]);
        }

        // Create paths
        int[][] paths = new int[12][];
        paths[0] = new int[]{1, 7, 3};
        paths[1] = new int[]{1, 5, 7};
        paths[2] = new int[]{0, 5, 1};
        paths[3] = new int[]{0, 4, 5};
        paths[4] = new int[]{2, 4, 0};
        paths[5] = new int[]{2, 6, 4};
        paths[6] = new int[]{3, 6, 2};
        paths[7] = new int[]{3, 7, 6};
        paths[8] = new int[]{0, 3, 2};
        paths[9] = new int[]{0, 1, 3};
        paths[10] = new int[]{5, 6, 7};
        paths[11] = new int[]{5, 4, 6};

        // Compute Box
        return new ConvexMesh(bboxPoint, paths, culling);
    }
}
