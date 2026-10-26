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
package org.amapvox.commons.math.geometry;

import javax.vecmath.Point3f;


/**
 *
 * @author Julien Heurtebize (julienhtbe@gmail.com)
 */


public class BoundingBox3F {
    
    public Point3f min;
    public Point3f max;
    
    public BoundingBox3F(){
        min = new Point3f();
        max = new Point3f();
    }

    public BoundingBox3F(Point3f min, Point3f max) {
        this.min = min;
        this.max = max;
    }
    
    public void keepLargest(BoundingBox3F boundingBox3F){
        
        float xMin, yMin, zMin;
        float xMax, yMax, zMax;
        
        if(boundingBox3F.min.x < min.x){
            xMin = boundingBox3F.min.x;
        }else{
            xMin = min.x;
        }
        
        if(boundingBox3F.min.y < min.y){
            yMin = boundingBox3F.min.y;
        }else{
            yMin = min.y;
        }
        
        if(boundingBox3F.min.z < min.z){
            zMin = boundingBox3F.min.z;
        }else{
            zMin = min.z;
        }
        
        if(boundingBox3F.max.x > max.x){
            xMax = boundingBox3F.max.x;
        }else{
            xMax = max.x;
        }
        
        if(boundingBox3F.max.y > max.y){
            yMax = boundingBox3F.max.y;
        }else{
            yMax = max.y;
        }
        
        if(boundingBox3F.max.z > max.z){
            zMax = boundingBox3F.max.z;
        }else{
            zMax = max.z;
        }
        
        this.min = new Point3f(xMin, yMin, zMin);
        this.max = new Point3f(xMax, yMax, zMax);
    }
}
