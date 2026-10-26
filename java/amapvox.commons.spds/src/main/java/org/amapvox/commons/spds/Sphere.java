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
package org.amapvox.commons.spds;

import javax.vecmath.Point3d;


/**
 *
 * @author Julien Heurtebize (julienhtbe@gmail.com)
 */
public class Sphere {
    
    private Point3d center;
    private float radius;
    
    public Sphere(){
        
        this.radius = 1.0f;
        this.center = new Point3d();
    }
    
    public Sphere(float radius){
        
        this.radius = radius;
        this.center = new Point3d();
    }
    
    public Sphere(Point3d center){
        
        this.radius = 1.0f;
        this.center = center;
    }
    
    public Sphere(Point3d center, float radius){
        
        this.radius = radius;
        this.center = center;
    }

    public Point3d getCenter() {
        return center;
    }

    public void setCenter(Point3d center) {
        this.center = center;
    }

    public float getRadius() {
        return radius;
    }

    public void setRadius(float radius) {
        this.radius = radius;
    }
    
    public double distanceTo(Point3d target){
        return center.distance(target);
    }
}
