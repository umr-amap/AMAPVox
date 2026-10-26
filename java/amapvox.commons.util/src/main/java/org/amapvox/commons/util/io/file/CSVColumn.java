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

/**
 * Represents a column in a CSV file.
 * @author Julien Heurtebize
 */
public class CSVColumn {
    
    private final int index;
    private final String name;
    private final Class type;

    /**
     * 
     * @param name Name of the column.
     * @param index Index of the column in the CSV file
     * @param type Type of column's values.
     */
    public CSVColumn(String name, int index, Class type) {
        this.name = name;
        this.index = index;
        this.type = type;
    }

    /**
     * Get the name of the column.
     * @return 
     */
    public String getName() {
        return name;
    }

    /**
     * Get the type of column's values.
     * @return A {@link Class} object.
     */
    public Class getType() {
        return type;
    }

    /**
     * Get the index of the column in the CSV file.
     * @return 
     */
    public int getIndex() {
        return index;
    }
}
