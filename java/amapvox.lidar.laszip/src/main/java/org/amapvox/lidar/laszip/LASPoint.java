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
package org.amapvox.lidar.laszip;

import com.sun.jna.Structure;
import java.util.Arrays;
import java.util.List;

/**
 *
 * @author pverley
 */
public class LASPoint extends Structure {

    public int x, y, z;
    public short intensity;
    public byte return_number;
    public byte number_of_returns;
    public byte classification;
    public byte user_data;
    public short point_source_ID;
    public double gps_time;
    public short[] rgb = new short[4];

    @Override
    protected List<String> getFieldOrder() {

        return Arrays.asList(new String[]{
            "x",
            "y",
            "z",
            "intensity",
            "return_number",
            "number_of_returns",
            "classification",
            "user_data",
            "point_source_ID",
            "gps_time",
            "rgb"
        });
    }

    @Override
    public String toString() {

        StringBuilder s = new StringBuilder();
        s.append("x ").append(x);
        s.append(" y ").append(y);
        s.append(" z ").append(z);
        s.append(" i ").append(intensity);
        s.append(" r ").append(return_number);
        s.append(" n ").append(number_of_returns);
        s.append(" c ").append(classification);
        s.append(" u ").append(user_data);
        s.append(" p ").append(point_source_ID);
        s.append(" t ").append(gps_time);
        return s.toString();
    }

}
