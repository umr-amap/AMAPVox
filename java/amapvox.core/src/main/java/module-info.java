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
module amapvox.core {
    
    // java modules
    requires java.logging;
    requires java.desktop;
    
    // umr amap modules
    requires amapvox.commons.util;
    requires amapvox.commons.math;
    requires amapvox.commons.raster;
    requires amapvox.commons.spds;
    requires amapvox.commons.raytracing;
    requires amapvox.lidar.commons;
    requires amapvox.lidar.gridded;
    requires amapvox.lidar.riegl;
    
    // external modules 
    requires log4j;
    
    // automatic modules
    requires org.apache.commons.lang3;
    requires sis.jhdf5;
    requires cdm;
    requires laszip4j;
    
    // exports
    exports org.amapvox.commons;
    exports org.amapvox.deprecated;
    exports org.amapvox.shot;
    exports org.amapvox.shot.filter;
    exports org.amapvox.shot.weight;
    exports org.amapvox.voxelfile;
    exports org.amapvox.voxelisation;
    exports org.amapvox.voxelisation.gridded;
    exports org.amapvox.voxelisation.las;
    exports org.amapvox.voxelisation.output;
    exports org.amapvox.voxelisation.postproc;
    exports org.amapvox.voxelisation.txt;
    
}
