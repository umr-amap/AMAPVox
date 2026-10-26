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
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author calcul
 */
public class CommandLineParser {
    
    private final Map<String, String> named;
    private final List<String> unnamed;
    private final List<String> raw;

    public CommandLineParser(String[] args) {
        
        named = new HashMap<>();
        unnamed = new ArrayList<>();
        raw = new ArrayList<>(args.length);
        
        for(String s : args){
            
            if(s.contains("=")){
                String[] split = s.split("=");
                if(split.length == 2){
                    
                    if(split[0].length() > 2){
                        
                        String name = split[0].substring(2);
                        String value = split[1];
                        named.put(name, value);
                    }
                }
            }else{
                unnamed.add(s);
            }
            
            raw.add(s);
        }
    }

    public Map<String, String> getNamed() {
        return named;
    }

    public List<String> getUnnamed() {
        return unnamed;
    }

    public List<String> getRaw() {
        return raw;
    }
    
}
