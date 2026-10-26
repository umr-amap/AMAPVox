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
module amapvox.gui {
    
    // java modules
    requires java.datatransfer;
    requires java.logging;
    requires java.prefs;
    requires transitive java.desktop;
    
    // javafx modules
    requires transitive javafx.base;
    requires transitive javafx.controls;
    requires transitive javafx.fxml;
    requires transitive javafx.graphics;
    
    // amapvox modules
    requires amapvox.commons.raytracing;
    requires amapvox.commons.spds;
    requires amapvox.lidar.commons;
    requires amapvox.lidar.gridded;
    requires amapvox.lidar.gui;
    requires amapvox.lidar.riegl;
    requires transitive amapvox.canopy;
    requires transitive amapvox.commons.javafx;
    requires transitive amapvox.commons.math;
    requires transitive amapvox.commons.raster;
    requires transitive amapvox.commons.util;
    requires transitive amapvox.core;
    requires transitive amapvox.viewer3d;
    
    // external modules
    requires log4j;
    requires org.controlsfx.controls;
    requires org.jfree.jfreechart;
    requires vecmath;
    
    // opens to javafx.fxml
    opens org.amapvox.gui to javafx.fxml;
    opens org.amapvox.gui.configuration to javafx.fxml;
    opens org.amapvox.gui.task to javafx.fxml;
    opens org.amapvox.gui.logging to log4j;
    opens org.amapvox.gui.chart to amapvox.core;
    opens org.amapvox.gui.viewer3d to amapvox.core;
    
    // exports
    exports org.amapvox.gui;

}
