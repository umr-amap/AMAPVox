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
package org.amapvox.commons.util;

/**
 *
 * @author Julien Heurtebize (julienhtbe@gmail.com)
 */
public class PairingFunction {
    
    public static int generateID(int nb1, int nb2){
        
        int id=(int) (0.5*(nb1+nb2)*(nb1+nb2+1)+nb2);

	return id;
    }
    
    public static int[] getIDsFromID(int z){
        
        int w,t,x,y;

	w=(int) Math.floor((Math.sqrt((8*z)+1)-1)/2);
	t=((w*w)+w)/2;
	y=z-t;
	x=w-y;
        
        int[] result = new int[2];
        result[0] = x;
        result[1] = y;

	return result;
    }
}
