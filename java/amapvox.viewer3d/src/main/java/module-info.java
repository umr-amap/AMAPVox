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
module amapvox.viewer3d {
    
    // java modules
    requires java.desktop;
    requires java.logging;
    
    // javafx module
    requires transitive javafx.fxml;
    
    // automatic modules
    requires vecmath;
    requires jogl.all;
    requires gluegen.rt;
    requires org.apache.commons.lang3;
    requires commons.math3;
    requires trove4j;
    requires org.controlsfx.controls;
    requires exp4j;
    
    // umr amap modules
    requires amapvox.core;
    requires amapvox.commons.util;
    requires amapvox.commons.math;
    requires amapvox.commons.spds;
    requires amapvox.commons.format;
    requires amapvox.commons.raytracing;
    requires amapvox.commons.raster;
    
    // javafx modules
    requires javafx.controls;
    
    // external modules
    
    
    // opens to javafx.fxml
    opens org.amapvox.viewer3d to javafx.fxml;
    
    // exports
    exports org.amapvox.viewer3d;
    exports org.amapvox.viewer3d.event;
    exports org.amapvox.viewer3d.loading.shader;
    exports org.amapvox.viewer3d.loading.texture;
    exports org.amapvox.viewer3d.mesh;
    exports org.amapvox.viewer3d.object.camera;
    exports org.amapvox.viewer3d.object.scene;
    exports org.amapvox.viewer3d.renderer;
    
}
