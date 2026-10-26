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
package org.amapvox.commons.util.io.file;

import java.util.HashMap;
import java.util.Map;

/**
 * Represents a line in a CSV file.
 * @author Julien Heurtebize
 */
public class CSVLine {

    private final Map<String, Object> map ;
    
    public CSVLine() {
        map = new HashMap<>();
    }
    
    /**
     * Add a column to the line with the specified name and value.
     * @param <T> 
     * @param key Name of the column.
     * @param value Value of the field.
     */
    public <T> void setAttribute(String key, T value){
        map.put(key, value);
    }
    
    /**
     * Get a column with the specified name.
     * @param <T>
     * @param key Name of the column.
     * @return The value of the field.
     */
    public <T> T getAttribute(String key){
        
        return (T)map.get(key);
    }
    
    
}
