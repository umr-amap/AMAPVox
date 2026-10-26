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
package org.amapvox.viewer3d.object.scene;

import org.amapvox.viewer3d.loading.shader.BillboardShader;
import org.amapvox.viewer3d.mesh.GLMeshFactory;
import javax.vecmath.Point3f;
import javax.vecmath.Vector3f;

/**
 *
 * @author Julien Heurtebize
 */
public class BillboardSceneObject extends SimpleSceneObject2{

    public BillboardSceneObject(Point3f billboardCenter, float billboardSize, Vector3f color) {
        
        super(GLMeshFactory.createPlane(new Vector3f(), billboardSize, billboardSize), false);
        
        this.shader = new BillboardShader();
        ((BillboardShader)this.shader).setBillboardCenter(new Vector3f(billboardCenter.x, billboardCenter.y, billboardCenter.z));
        ((BillboardShader)this.shader).setBillboardSize(billboardSize);
        ((BillboardShader)this.shader).setBillboardColor(color);
    }
}
