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
public class InstancedGLMesh extends GLMesh{
    
    public FloatBuffer instancePositionsBuffer;
    public FloatBuffer instanceColorsBuffer;
    private int instanceNumber;
    
    
    public InstancedGLMesh(GLMesh glMesh, int instanceNumber){
        
        super();
        this.instanceNumber = instanceNumber;
        this.vertexBuffer = glMesh.vertexBuffer;
        this.indexBuffer = glMesh.indexBuffer;
        this.colorBuffer = glMesh.colorBuffer;
        this.normalBuffer = glMesh.normalBuffer;
        this.vertexCount = glMesh.vertexCount;
    }

    @Override
    public void draw(GL3 gl, DrawType drawType) {
        gl.glDrawElementsInstanced(drawType.get(), vertexCount, GL3.GL_UNSIGNED_INT, 0, instanceNumber);
    }

    @Override
    public void initBuffers(GL3 gl, long maximumTotalBufferSize) {
        
        if(getVboId() <= 0 || getIboId() <= 0){
            initVBOAndIBO(gl);
        }
        
        
        FloatBuffer[] floatBuffers = new FloatBuffer[]{vertexBuffer};
        
        bindBuffer(gl);
        
        totalBuffersSize = maximumTotalBufferSize;
        gl.glBufferData(GL3.GL_ARRAY_BUFFER, totalBuffersSize, null, GL3.GL_STATIC_DRAW);
        
        for (FloatBuffer buffer : floatBuffers) {
            addSubBuffer(gl, buffer);
        }
        
        sendIBOData(gl);
        
        unbindBuffer(gl);
    }

    public int getInstanceNumber() {
        return instanceNumber;
    }

    public void setInstanceNumber(int instanceNumber) {
        this.instanceNumber = instanceNumber;
    }
    
}
