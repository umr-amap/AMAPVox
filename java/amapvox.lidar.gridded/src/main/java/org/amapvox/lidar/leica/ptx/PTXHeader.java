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
package org.amapvox.lidar.leica.ptx;

import org.amapvox.lidar.gridded.PointScanHeader;
import javax.vecmath.Point3d;

/**
 * This class represents the header of a scan into a PTX file (a PTX file may
 * have multiple scans).
 *
 * @author Julien Heurtebize
 */
public class PTXHeader extends PointScanHeader {

    private Point3d scannerRegisteredPosition;
    private Point3d scannerRegisteredAxisX;
    private Point3d scannerRegisteredAxisY;
    private Point3d scannerRegisteredAxisZ;

    /**
     * Get the scanner registered position.
     *
     * @return The scanner registered position as a 3d point
     */
    public Point3d getScannerRegisteredPosition() {
        return scannerRegisteredPosition;
    }

    /**
     * Set the scanner registered position.
     *
     * @param scannerRegisteredPosition The scanner registered position as a 3d
     * point
     */
    public void setScannerRegisteredPosition(Point3d scannerRegisteredPosition) {
        this.scannerRegisteredPosition = scannerRegisteredPosition;
    }

    /**
     * Get the scanner registered axis X
     *
     * @return The scanner registered axis X as a 3d point
     */
    public Point3d getScannerRegisteredAxisX() {
        return scannerRegisteredAxisX;
    }

    /**
     * Set the scanner registered axis X
     *
     * @param scannerRegisteredAxisX The scanner registered axis X as a 3d point
     */
    public void setScannerRegisteredAxisX(Point3d scannerRegisteredAxisX) {
        this.scannerRegisteredAxisX = scannerRegisteredAxisX;
    }

    /**
     * Get the scanner registered axis Y
     *
     * @return The scanner registered axis Y as a 3d point
     */
    public Point3d getScannerRegisteredAxisY() {
        return scannerRegisteredAxisY;
    }

    /**
     * Set the scanner registered axis Y
     *
     * @param scannerRegisteredAxisY The scanner registered axis Y as a 3d point
     */
    public void setScannerRegisteredAxisY(Point3d scannerRegisteredAxisY) {
        this.scannerRegisteredAxisY = scannerRegisteredAxisY;
    }

    /**
     * Get the scanner registered axis Z
     *
     * @return The scanner registered axis Z as a 3d point
     */
    public Point3d getScannerRegisteredAxisZ() {
        return scannerRegisteredAxisZ;
    }

    /**
     * Set the scanner registered axis Z
     *
     * @param scannerRegisteredAxisZ The scanner registered axis Z as a 3d point
     */
    public void setScannerRegisteredAxisZ(Point3d scannerRegisteredAxisZ) {
        this.scannerRegisteredAxisZ = scannerRegisteredAxisZ;
    }
}
