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

import com.jogamp.common.nio.Buffers;
import com.jogamp.opengl.GL3;
import org.amapvox.commons.math.util.MatrixUtility;
import java.nio.FloatBuffer;
import javax.vecmath.Matrix4f;

/**
 *
 * @author Julien Heurtebize
 */
public class UniformMat4F extends Uniform{

    private FloatBuffer value;
    
    public UniformMat4F(String name) {
        super(name);
    }
    
    public UniformMat4F(String name, Shader shader) {
        super(name, shader);
    }

    @Override
    public void update(GL3 gl, int location) {
        
        gl.glUniformMatrix4fv(location, 1, false, value);
    }

    public void setValue(Matrix4f value) {
        
        this.value = Buffers.newDirectFloatBuffer(MatrixUtility.toFloatArray(value));
        notifyOwners();
    }
    
}
