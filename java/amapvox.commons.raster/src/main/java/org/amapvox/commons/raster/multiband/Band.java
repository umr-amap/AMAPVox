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

import org.amapvox.commons.raster.multiband.BCommon.NumberOfBits;
import static org.amapvox.commons.raster.multiband.BCommon.encodebool;



/**
 *
 * @author calcul
 */


public class Band {
    
    
    private final boolean[][][] data;
    private final int width;
    private final int height;
    private final short numberOfBits;
    
    public Band(int width, int height, NumberOfBits numberOfBits){
        
        this.numberOfBits = numberOfBits.getNumberOfBits();
        this.width = width;
        this.height = height;
        
        data = new boolean[height][width][this.numberOfBits];
    }
    
    public void setPixel(int posX, int posY, boolean[] color){
        
        if(posX < 0 || posX > width-1 || posY < 0 || posY > height-1){
            
            //logger.warn("Cannot set pixel to position "+posX+","+posY +" ; band size (width/height): "+width+"/"+height);
            return;
        }
        
        data[posY][posX] = color;
    }
    
    public byte[] getRow(int rowID){
        
        byte[] row = new byte[(width*numberOfBits)/8];
        
        int count = 0;
        int currentNumberOfBits = 0;
        boolean[] byteOfBoolean = new boolean[8];
        
        for (boolean[] bits : data[rowID]) {
                        
            for(boolean bit : bits){
                                
                byteOfBoolean[currentNumberOfBits] = bit;
                
                currentNumberOfBits++;
                
                if(currentNumberOfBits == 8){
                    
                    row[count] = encodebool(byteOfBoolean);
                    count++;
                    byteOfBoolean = new boolean[8];
                    currentNumberOfBits = 0;
                }
            }
        }
        
        return row;
    }
}
