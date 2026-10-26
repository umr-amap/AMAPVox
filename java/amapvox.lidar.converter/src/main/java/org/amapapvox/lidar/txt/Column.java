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

/**
 *
 * @author Julien Heurtebize
 */
public class Column {
    
    public enum Type{
        
        INTEGER("INTEGER"),
        LONG("LONG"),
        FLOAT("FLOAT"),
        DOUBLE("DOUBLE"),
        BOOLEAN("BOOLEAN"),
        STRING("STRING");
        
        private final String name;
        
        private Type(String name){
            this.name = name;
        }
        
        public static Type fromString(String name){
            
            switch(name){
                case "INTEGER":
                    return INTEGER;
                case "LONG":
                    return LONG;
                case "FLOAT":
                    return FLOAT;
                case "DOUBLE":
                    return DOUBLE;
                case "BOOLEAN":
                    return BOOLEAN;
                case "STRING":
                    return STRING;
                default:
                    return null;
            }
        }

        @Override
        public String toString() {
            return name;
        }
    }
    
    private final String name;
    private final Type type;

    public Column(String name, Type type) {
        this.name = name;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public Type getType() {
        return type;
    }
}
