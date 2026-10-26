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
package org.amapvox.viewer3d.loading.shader;

import com.jogamp.opengl.GL3;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Julien Heurtebize
 */
public abstract class Uniform {
    
    protected final String name;
    protected final List<Shader> owners;
    protected boolean dirty; //if true it means no shaders has updated the uniform
    
    public Uniform(String name){
        
        owners = new ArrayList<>();
        
        this.name = name;
    }
    
    public Uniform(String name, Shader shader){
        
        owners = new ArrayList<>();
        
        this.name = name;
        
        owners.add(shader);
        
    }
    
    public void addOwner(Shader shader){
        owners.add(shader);
    }
    
    public void notifyOwners(){
        
        if(!owners.isEmpty()){
            
            dirty = false;
            
            for (Shader owner : owners) {
                owner.notifyDirty(this);
            }
            
        }else{
            dirty = true;
        }
        
    }

    public String getName() {
        return name;
    }

    public boolean isDirty() {
        return dirty;
    }
    
    public abstract void update(GL3 gl, int location); 
}
