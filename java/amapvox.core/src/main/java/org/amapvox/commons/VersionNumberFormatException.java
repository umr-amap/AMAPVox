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
package org.amapvox.commons;

/**
 *
 * @author pverley
 */
/**
 * Thrown to indicate that the application has attempted to convert a string to
 * version number {major}.{minor}.{patch}, but that the string does not have the
 * appropriate format. Copy of NumberFormatException.java
 */
public class VersionNumberFormatException extends IllegalArgumentException {

    /**
     * Constructs a <code>VersionNumberFormatException</code> with no detail
     * message.
     */
    public VersionNumberFormatException() {
        super();
    }

    /**
     * Constructs a <code>VersionNumberFormatException</code> with the specified
     * detail message.
     *
     * @param s the detail message.
     */
    public VersionNumberFormatException(String s) {
        super(s);
    }

    /**
     * Factory method for making a <code>VersionNumberFormatException</code>
     * given the specified input which caused the error.
     *
     * @param s the input causing the error
     */
    static VersionNumberFormatException forInputString(String s) {
        return new VersionNumberFormatException("For input string: \"" + s + "\" (expected {major}(.{minor}(.{patch})))");
    }
}
