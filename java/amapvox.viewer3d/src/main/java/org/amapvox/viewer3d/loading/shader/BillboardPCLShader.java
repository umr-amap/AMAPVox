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

import javax.vecmath.Vector3f;

/**
 *
 * @author Julien Heurtebize
 */
public class BillboardPCLShader extends Shader{
    
    private final Uniform3F billboardCenter;
    private final Uniform1f billboardSize;
    
    public BillboardPCLShader(){
        
        super();
        
        setVertexShaderCode(loadCodeFromInputStream(getStream("/org/amapvox/viewer3d/shaders/instanceBillboardVertexShader.txt")));
        setFragmentShaderCode(loadCodeFromInputStream(getStream("/org/amapvox/viewer3d/shaders/InstanceFragmentShader.txt")));
        
        billboardCenter = new Uniform3F("billboardCenter");
        billboardSize = new Uniform1f("billboardSize");
    }
    
    public void setBillboardCenter(Vector3f center){
        billboardCenter.setValue(center);
        //notifyDirty(billboardCenter);
    }
    
    public void setBillboardSize(float size){
        billboardSize.setValue(size);
        //notifyDirty(billboardSize);
    }
}
