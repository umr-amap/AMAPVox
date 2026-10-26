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
package org.amapvox.lidar.commons;

/**
 *
 * @author pverley
 */
public enum LASClassification {

    CREATED_NEVER_CLASSIFIED(
            (short) 0, "Created, never classified"),
    UNCLASSIFIED(
            (short) 1, "Unclassified"),
    GROUND(
            (short) 2, "Ground"),
    LOW_VEGETATION(
            (short) 3, "Low vegetation"),
    MEDIUM_VEGETATION(
            (short) 4, "Medium vegetation"),
    HIGH_VEGETATION(
            (short) 5, "High vegetation"),
    BUILDING(
            (short) 6, "Building"),
    LOW_POINT(
            (short) 7, "Low point (noise)"),
    MODEL_KEY_POINT(
            (short) 8, "Model key-point (mass point)"),
    WATER(
            (short) 9, "Water"),
    RESERVED_10(
            (short) 10, "Reserved for ASPRS Definition"),
    RESERVED_11(
            (short) 11, "Reserved for ASPRS Definition"),
    OVERLAP_POINTS(
            (short) 12, "Overlap Points");

    private final short value;
    private final String description;

    private LASClassification(short value, String description) {
        this.value = value;
        this.description = description;
    }

    public short getValue() {
        return value;
    }

    public String getDescription() {
        return description;
    }
}
