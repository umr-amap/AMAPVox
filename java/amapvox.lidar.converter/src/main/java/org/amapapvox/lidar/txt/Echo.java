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
package org.amapapvox.lidar.txt;

/**
 *
 * @author Julien Heurtebize
 */
public class Echo {
    
    private double range;
    private Object[] objects;

    public Echo(double range, Object... objects) {
        this.range = range;
        this.objects = objects;
    }

    public double getRange() {
        return range;
    }

    public void setRange(double range) {
        this.range = range;
    }
    
    public double getXPosition(Shot shot){
        return shot.getXOrigin() + shot.getXDirection() * range;
    }
    
    public double getYPosition(Shot shot){
        return shot.getYOrigin() + shot.getYDirection() * range;
    }
    
    public double getZPosition(Shot shot){
        return shot.getZOrigin() + shot.getZDirection() * range;
    }

    public Object[] getObjects() {
        return objects;
    }
    
    public <T> T getAttribute(String name, ShotFileContext context){
        
        Integer index = context.getColumnIndex(name);
        
        Object o = objects[8 - index];
        return (T)o;
    }
}
