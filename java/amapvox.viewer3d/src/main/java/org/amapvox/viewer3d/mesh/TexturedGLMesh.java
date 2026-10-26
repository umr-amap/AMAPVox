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
package org.amapvox.viewer3d.mesh;

import com.jogamp.opengl.GL3;
import java.nio.FloatBuffer;

/**
 *
 * @author Julien Heurtebize (julienhtbe@gmail.com)
 */
public class TexturedGLMesh extends GLMesh{
    
    public FloatBuffer textureCoordinatesBuffer;

    public TexturedGLMesh() {
    }

    @Override
    public void initBuffers(GL3 gl, long maximumTotalBufferSize) {
        
        if(textureCoordinatesBuffer != null){
            
            initVBOAndIBO(gl);

            bindBuffer(gl);

            FloatBuffer[] floatBuffers = new FloatBuffer[]{vertexBuffer, textureCoordinatesBuffer};

            if(maximumTotalBufferSize == DEFAULT_SIZE){
                for (FloatBuffer buffer : floatBuffers) {
                    totalBuffersSize += buffer.capacity()*FLOAT_SIZE;
                }
            }else{
                totalBuffersSize = maximumTotalBufferSize;
            }

            gl.glBufferData(GL3.GL_ARRAY_BUFFER, totalBuffersSize, null, GL3.GL_STATIC_DRAW);

            for (FloatBuffer buffer : floatBuffers) {
                addSubBuffer(gl, buffer);
            }

            sendIBOData(gl);

            unbindBuffer(gl);
        }
    }

    @Override
    public void draw(GL3 gl, DrawType drawType) {
                
        gl.glDrawElements(drawType.get(), vertexCount, GL3.GL_UNSIGNED_INT, 0);
    }
}
