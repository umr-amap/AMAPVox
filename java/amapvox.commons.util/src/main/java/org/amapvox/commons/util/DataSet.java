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
package org.amapvox.commons.util;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

/**
 * DataSet tools
 * @author Julien Heurtebize (julienhtbe@gmail.com)
 */
public class DataSet {
    
    public static enum Mode{
        
        SUM(0),
        DISCARD(1),
        REMOVE(2);
        
        private final int mode;
        
        Mode(int m){
            this.mode = m;
        }
    }
    
    /**
     * Merge two maps between them by additionate columns values
     * @param dataSets list of datasets to merge
     * @param toMerge Array of the same size as dataset keys number to describe which columns are merged
     * @return
     */
    
    
    public static Map<String, Float[]> mergeMultipleDataSet(ArrayList<Map<String, Float[]>> dataSets, Mode[] toMerge){
        
        
        Map<String, Float[]> mergedDataset;
        if(!dataSets.isEmpty() ){
            mergedDataset = dataSets.get(0);
        }else{
            return null;
        }
                
        for(int i=1;i<dataSets.size();i++){
            
            mergedDataset = mergeTwoDataSet(dataSets.get(i), mergedDataset, toMerge);
        }
        
        return mergedDataset;
    }
    
    public static Map<String, Float[]> mergeTwoDataSet(Map<String, Float[]> dataSet1, Map<String, Float[]> dataSet2, Mode[] toMerge){
        
        Map<String, Float[]> result = new LinkedHashMap<>();
        
        int count = 0;
        
        
        for(Entry entry:dataSet1.entrySet()){
            
            String key = entry.getKey().toString();
            
            Float[] values1 = (Float[]) entry.getValue();
            Float[] values2 = dataSet2.get(key);
            
            if(values1 != null && values2 != null){
                
                int maxSize = values1.length > values2.length ? values1.length : values2.length;
            
                Float[] resultValues = new Float[maxSize];

                if(toMerge[count] == Mode.SUM){

                    for(int i=0;i<maxSize;i++){


                        if(i < values1.length && i < values2.length){

                            if(Float.isNaN(values1[i] ) && Float.isNaN(values2[i] )){
                                //keep NaN
                            }else if(Float.isNaN(values1[i] )){
                                values1[i] = 0f;
                            }else if(Float.isNaN(values2[i] )){
                                values2[i] = 0f;
                            }

                            resultValues[i] = values1[i] + values2[i];

                        }else if(i >= values1.length){
                            resultValues[i] = values2[i];
                        }else{
                            resultValues[i] = values1[i];
                        }
                    }

                    result.put(key, resultValues);

                }else{
                    result.put(key, values1.length > values2.length ? values1 : values2);
                }
            }
            
            
            
            count++;
        }
        
        return result;
    }
}