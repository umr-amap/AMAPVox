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
module amapvox.commons.javafx {
    
    // java modules
    requires java.desktop;
    requires java.logging;
    
    // umr amap modules
    requires amapvox.commons.math;
    requires amapvox.commons.util;
    
    // automatic modules
    requires vecmath;
    requires org.apache.pdfbox;
    requires org.jfree.jfreechart;
    requires org.jfree.fxgraphics2d;
    requires org.jfree.jfreesvg;
    
    // javafx modules
    requires javafx.base;
    requires javafx.controls;
    requires javafx.graphics;
    requires javafx.fxml;
    
    // opens commons-javafx modules for fxml
    opens org.amapvox.commons.javafx to javafx.fxml;
    opens org.amapvox.commons.javafx.io to javafx.fxml;
    opens org.amapvox.commons.javafx.matrix to javafx.fxml;    
    
    // exports commons-javafx
    exports org.amapvox.commons.javafx;
    exports org.amapvox.commons.javafx.chart;
    exports org.amapvox.commons.javafx.io;
    exports org.amapvox.commons.javafx.matrix;
}
