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
package org.amapvox.lidar.faro;

import org.amapvox.lidar.gridded.GriddedPointScan;
import org.amapvox.lidar.gridded.LPoint;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;

/**
 *
 * @author pverley
 */
public class XYBScan extends GriddedPointScan {
    
    public XYBScan(File file) {
        super(file);
        this.returnMissingPoint = false;
    }
    
    @Override
    public void open() throws IOException {
        readHeader();
    }
    
    @Override
    public void readHeader() throws FileNotFoundException, IOException {
        
        XYBIterator xybIterator = new XYBIterator(getFile());
        this.header = xybIterator.getHeader();
    }

    @Override
    public void readPointCloud() throws FileNotFoundException, IOException {
        // nothing to do, file is read on the fly whith iterator
    }

    @Override
    public Iterator<LPoint> iterator() {

        try {
            return new XYBIterator(getFile());
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }

}
