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

import java.util.Arrays;

/**
 *
 * @author pverley
 */
public class ArrayUtils {

    public static double[] parseDoubleArray(String s) throws NumberFormatException {

        String str = s.trim();

        // remove leading & trainling parenthesis or brackets
        if ((str.startsWith("(") && str.endsWith(")")) || ((str.startsWith("[") && str.endsWith("]")))) {
            str = str.substring(1, str.length() - 1);
        }

        // split, trim and convert to double array
        return Arrays.stream(str.split(guessSeparator(str)))
                .map(String::trim)
                .mapToDouble(Double::valueOf)
                .toArray();
    }
    
    public static int[] parseIntArray(String s) throws NumberFormatException {

        String str = s.trim();

        // remove leading & trainling parenthesis or brackets
        if ((str.startsWith("(") && str.endsWith(")")) || ((str.startsWith("[") && str.endsWith("]")))) {
            str = str.substring(1, str.length() - 1);
        }

        // split, trim and convert to double array
        return Arrays.stream(str.split(guessSeparator(str)))
                .map(String::trim)
                .mapToInt(Integer::valueOf)
                .toArray();
    }

    /**
     * Guess separator in a string representation of numeric array.
     * Default separator is COMA.
     */
    private static String guessSeparator(String s) {

        // guess separator
        String[] separators = new String[]{",", " ", ";", "\t", ":"};
        for (String guess : separators) {
            if (s.contains(guess) && s.split(guess).length >= 1) {
                return guess;
            }
        }
        return separators[0];
    }

}
