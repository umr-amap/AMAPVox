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
package org.amapvox.commons.raytracing.geometry;

import javax.vecmath.Vector3d;

/**
 * information about intersection (distance and normal at the intersection)
 * @author DAUZAT/Cresson; August 2012
 */
public class Intersection implements java.lang.Comparable{

	private final Vector3d	normal;
	public	double		distance;

	public Intersection (double distance, Vector3d normal){
		this.distance	= distance;
		this.normal		= normal;
	}
	
	public double getDistance () {
		return distance;
	}
	
	public Vector3d getNormal () {
		return normal;
	}

	@Override
	public int compareTo(Object o) {
		if (((Intersection) o).distance>distance)
			return -1;
		return 1;
	}

	
}
