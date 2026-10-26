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
import javax.vecmath.Vector3d;

/**
 * Convex mesh class
 * @author Cresson
 *
 */
public class ConvexMesh extends TriangulatedMesh implements VolumicShape{

	public ConvexMesh (Point3d[] points, int[][] paths) {
		super (points, paths);
	}
	public ConvexMesh (Point3d[] points, int[][] paths, boolean culling) {
		super (points, paths, culling);
	}

	@Override
	public boolean contains(Point3d point) {
		for (int i = 0 ; i < paths.length ; i++) {
			Point3d p = new Point3d(points[paths[i][0]]);
			Vector3d v = new Vector3d(point.x - p.x, point.y - p.y, point.z - p.z);

			if (normals[i].dot (v) >= 0)
				return false;
		}
		return true;
	}

}
