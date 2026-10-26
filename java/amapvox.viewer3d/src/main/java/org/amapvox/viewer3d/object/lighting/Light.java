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
package org.amapvox.viewer3d.object.lighting;

import javax.vecmath.Point3f;
import javax.vecmath.Vector3f;


/**
 *
 * @author Julien Heurtebize (julienhtbe@gmail.com)
 */
public class Light {
    
    public Point3f position;
    public Vector3f ambient;
    public Vector3f diffuse;
    public Vector3f specular;
    
    public Light(){
        
        ambient = new Vector3f(1.0f, 1.0f, 1.0f);
        diffuse = new Vector3f(1.0f, 1.0f, 1.0f);
        specular = new Vector3f(1.0f, 1.0f, 1.0f);
        position = new Point3f(0, 0, 100);
    }
}
