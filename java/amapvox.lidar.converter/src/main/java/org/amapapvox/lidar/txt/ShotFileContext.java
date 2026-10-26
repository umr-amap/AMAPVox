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
package org.amapapvox.lidar.txt;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author Julien Heurtebize
 */
public class ShotFileContext {
    
    private final Map<String, Integer> userAttributesByName;
    private final Map<Integer, String> userAttributesByIndex;
    private final Map<Integer, Column.Type> userAttributesTypesByIndex;
    private final Map<String, Column.Type> userAttributesTypesByName;
    
    private Column[] extraColumns;
    
    public ShotFileContext(Column... extraColumns){
             
        this.extraColumns = extraColumns;
        
        userAttributesByName = new HashMap<>();
        userAttributesByIndex = new HashMap<>();
        userAttributesTypesByIndex = new HashMap<>();
        userAttributesTypesByName = new HashMap<>();
        
        int columnIndex = 8;
        for(Column column : extraColumns){
            userAttributesByName.put(column.getName(), columnIndex);
            userAttributesByIndex.put(columnIndex, column.getName());
            userAttributesTypesByName.put(column.getName(), column.getType());
            userAttributesTypesByIndex.put(columnIndex, column.getType());
            columnIndex++;
        }
    }

    
    public int getColumnIndex(String name){
        return userAttributesByName.get(name);
    }
    
    public String getColumnName(int index){
        return userAttributesByIndex.get(index);
    }
    
    public Column.Type getColumnType(int index){
        return userAttributesTypesByIndex.get(index);
    }
    
    public Column.Type getColumnType(String name){
        return userAttributesTypesByName.get(name);
    }

    public Column[] getExtraColumns() {
        return extraColumns;
    }
}
