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
package org.amapvox.voxelisation.las;

/**
 *
 * @author pverley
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
     * classification (ground = 2, unclassified = 1)
     */
    public int classification;

    public boolean flawed = false;
    
    /**
     * extra bytes value used for relative echo weight
     */
    public float weight;

    public LasPoint(double x, double y, double z, int r, int n, short classification, double t, float weight) {

        this.x = x;
        this.y = y;
        this.z = z;
        this.r = r;
        this.n = n;
        this.classification = classification;
        this.t = t;
        this.weight = weight;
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
                .append(" classification ").append(classification)
                .append(" weight ").append(weight);
        return sb.toString();
    }
}
