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
package org.amapvox.lidar.jlas;

import org.amapvox.commons.util.ByteConverter;

/**
 * Represents the structure of a las point, with the following basics
 * informations: x, y, z, echo range, echo number, recorded time (gps),
 * intensity, classification.
 * <p>
 * Warning : This class is used by the native library and should not be moved to
 * another package.</p>
 *
 * @author Julien Heurtebize (julienhtbe@gmail.com)
 */
public class LasPoint implements Comparable<LasPoint> {

    public final static int CLASSIFICATION_CREATED_NEVER_CLASSIFIED = 0;
    public final static int CLASSIFICATION_UNCLASSIFIED = 1;
    public final static int CLASSIFICATION_GROUND = 2;
    public final static int CLASSIFICATION_LOW_VEGETATION = 3;
    public final static int CLASSIFICATION_MEDIUM_VEGETATION = 4;
    public final static int CLASSIFICATION_HIGH_VEGETATION = 5;
    public final static int CLASSIFICATION_BUILDING = 6;
    public final static int CLASSIFICATION_LOW_POINT = 7;
    public final static int CLASSIFICATION_MODEL_KEY_POINT = 8;
    public final static int CLASSIFICATION_WATER = 9;

    /**
     * las point location
     */
    public double x;
    public double y;
    public double z;

    /**
     * echo range
     */
    public int r;

    /**
     * echo number
     */
    public int n;

    /**
     * recorded time
     */
    public double t;

    /**
     * intensity
     */
    public int i;

    /**
     * classification (ground = 2, unclassified = 1)
     */
    public int classification;
    
    public boolean flawed = false;

    public LasPoint(int x, int y, int z, byte returnNumber, byte numberOfReturns, int intensity, byte classification, double gpsTime) {

        this.x = x;
        this.y = y;
        this.z = z;

        this.i = ByteConverter.unsignedShortToInteger(intensity);
        this.r = ByteConverter.unsignedByteToShort(returnNumber);
        this.n = ByteConverter.unsignedByteToShort(numberOfReturns);

        this.classification = classification & 0x1f; //récupération des 5 lower bits
        this.t = gpsTime;
    }

    public LasPoint(double x, double y, double z, int r, int n, int i, short classification, double t) {

        this.x = x;
        this.y = y;
        this.z = z;

        this.r = r;
        this.n = n;
        this.classification = classification;
        this.i = i;
        this.t = t;
    }

    /**
     * Compare gps time values
     *
     * @param point point to compare
     */
    @Override
    public int compareTo(LasPoint point) {

        if (point.t > this.t) {
            return -1;
        } else if (point.t < this.t) {
            return 1;
        } else {
            return 0;
        }
    }

    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();
        sb.append("LAS point x ").append((float) x)
                .append(" y ").append((float) y)
                .append(" z ").append((float) z)
                .append(" rank ").append(r)
                .append(" nEcho ").append(n)
                .append(" time ").append(t)
                .append(" classification ").append(classification);
        return sb.toString();
    }
}
