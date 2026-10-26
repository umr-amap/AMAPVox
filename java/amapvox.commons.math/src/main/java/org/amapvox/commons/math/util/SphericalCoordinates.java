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
package org.amapvox.commons.math.util;

import javax.vecmath.Point3d;
import javax.vecmath.Tuple3d;
import javax.vecmath.Tuple3f;

/**
 *
 * @author calcul
 */
public class SphericalCoordinates {

    private final double azimut;
    private final double zenith;
    private final double radius;
    
    public SphericalCoordinates(double azimut, double zenith) {
        this(azimut, zenith, 1.d);
    }

    public SphericalCoordinates(double azimut, double zenith, double radius) {
        this.azimut = azimut;
        this.zenith = zenith;
        this.radius = radius;
    }

    public final static Point3d toCartesian(double azimut, double zenith, double radius) {

        return new Point3d(
                radius * Math.sin(zenith) * Math.cos(azimut),
                radius * Math.sin(zenith) * Math.sin(azimut),
                radius * Math.cos(zenith));
    }
    
    public final static Point3d toCartesian(double azimut, double zenith) {
        return toCartesian(azimut, zenith, 1.d);
    }
    
    public static final SphericalCoordinates fromCartesian(double x, double y, double z) {
        
        double radius = Math.sqrt((x * x) + (y * y) + (z * z));
        double azimut = Math.atan2(y, x);
        double zenith = Math.acos(z / radius);
        return new SphericalCoordinates(azimut, zenith, radius);
    }
    
    public static final SphericalCoordinates fromCartesian(Tuple3d point) {
        return fromCartesian(point.x, point.y, point.z);
    }
    
    public static final SphericalCoordinates fromCartesian(Tuple3f point) {
        return fromCartesian(point.x, point.y, point.z);
    }

    public double getAzimut() {
        return azimut;
    }

    public double getZenith() {
        return zenith;
    }

    public double getElevation() {
        return Math.PI / 2.0 - zenith;
    }

    public double getRadius() {
        return radius;
    }
}
