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
package org.amapvox.gui.chart;

import java.awt.Color;
import org.amapvox.voxelfile.VoxelFileReader;
import java.io.File;

/**
 *
 * @author calcul
 */
public class VoxelFileChart{
        
    public File file;
    public VoxelFileReader reader;
    public boolean loaded;
    
    private final SeriesParameters seriesParameters;

    public VoxelFileChart(File file, String label, Color color) {
        this.file = file;
        this.loaded = false;
        this.seriesParameters = new SeriesParameters(label, color);
    }

    public SeriesParameters getSeriesParameters() {
        return seriesParameters;
    }

    @Override
    public String toString(){
        return file.toString();
    }
}