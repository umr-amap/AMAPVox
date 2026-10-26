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

import com.jogamp.common.nio.Buffers;
import org.amapvox.commons.format.mesh3d.Obj;
import org.amapvox.commons.format.mesh3d.ObjHelper;
import org.amapvox.viewer3d.loading.shader.SimpleShader;
import org.amapvox.viewer3d.loading.texture.Texture;
import org.amapvox.viewer3d.mesh.GLMesh;
import org.amapvox.viewer3d.mesh.GLMeshFactory;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import javax.vecmath.Point3f;
import javax.vecmath.Vector3f;

/**
 *
 * @author Julien Heurtebize (julienhtbe@gmail.com)
 */
public class SceneObjectFactory {

    public static SceneObject createTexturedPlane(Vector3f startPoint, float width, float height, Texture texture) {

        SceneObject sceneObject = new SimpleSceneObject(GLMeshFactory.createPlaneFromTexture(startPoint, texture, width, height), true);

        sceneObject.attachTexture(texture);

        return sceneObject;
    }

    public static SceneObject createTexturedPlane(Vector3f startPoint, Texture texture, int shaderId) {

        SceneObject sceneObject = new SimpleSceneObject(GLMeshFactory.createPlaneFromTexture(startPoint, texture, texture.getWidth(), texture.getHeight()), true);
        sceneObject.attachTexture(texture);

        return sceneObject;
    }

    public static SceneObject createGizmo() {

        SceneObject sceneObject = new SimpleSceneObject(GLMeshFactory.createLandmark(-5, 5), false);
        sceneObject.setPosition(new Point3f());

        SimpleShader colorShader = new SimpleShader();
        colorShader.setColor(new Vector3f(0, 0, 1));

        sceneObject.setShader(colorShader);
        sceneObject.setDrawType(GLMesh.DrawType.LINES);
        return sceneObject;
    }

    public static SimpleSceneObject createFlag() throws IOException {

        InputStream flag = SceneObjectFactory.class.getResource("/org/amapvox/viewer3d/mesh/flag.obj").openStream();
        InputStreamReader isr = new InputStreamReader(flag);

        Obj obj = ObjHelper.readObj(isr);

        GLMesh mesh = GLMeshFactory.createMesh(obj.getPoints(), obj.getNormals(), obj.get1DFaces());

        int nbPoints = obj.getPoints().length;
        float colorData[] = new float[nbPoints * 3];

        for (int i = 0, j = 0; i < nbPoints; i++, j += 3) {

            colorData[j] = 0;
            colorData[j + 1] = 0;
            colorData[j + 2] = 0;
        }

        mesh.colorBuffer = Buffers.newDirectFloatBuffer(colorData);

        SimpleSceneObject sceneObjectFlag = new SimpleSceneObject(mesh, false);

        return sceneObjectFlag;
    }

}
