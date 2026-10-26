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
package org.amapvox.lidar.gui;

import org.amapvox.lidar.commons.LidarProjectReader;
import org.amapvox.lidar.commons.LidarScanReader;
import org.amapvox.lidar.commons.MultiScanProjectReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/**
 *
 * @author pverley
 */
public class MultiScanProjectExtractor extends LidarProjectExtractor {

    private final String fileExt;
    private final LidarScanReader scanReader;

    public MultiScanProjectExtractor(String fileExt, LidarScanReader scanReader) {
        this.fileExt = fileExt;
        this.scanReader = scanReader;
    }

    @Override
    public LidarProjectReader getReader(File file) throws FileNotFoundException, IOException {
        return new MultiScanProjectReader(file, fileExt, scanReader);
    }

}
