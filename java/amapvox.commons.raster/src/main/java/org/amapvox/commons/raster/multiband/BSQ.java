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
package org.amapvox.commons.raster.multiband;

import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 *
 * @author calcul
 */


public class BSQ extends BRaster{

    public BSQ(File outputFile, BHeader header) {
        super(outputFile, header);
    }

    @Override
    public File writeImage() throws FileNotFoundException, IOException {
        
        try (DataOutputStream writer = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(outputFile)))){
            
            for(Band band : bands){
                
                for(int y=0;y<header.getNrows();y++){
                    byte[] bytes = band.getRow(y);
                    writer.write(bytes);
                }
            }
            
        }catch (FileNotFoundException ex) {
            throw new FileNotFoundException("File "+outputFile.getAbsolutePath()+" not found");
        } catch (IOException ex) {
            throw new IOException("An error occured during writing of file "+outputFile.getAbsolutePath(), ex);
        }
        
        return outputFile;
    }

    @Override
    public void writeColorFile() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public void writeStatisticsFile() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
    
}
