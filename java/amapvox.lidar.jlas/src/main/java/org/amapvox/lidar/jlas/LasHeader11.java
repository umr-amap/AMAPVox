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

/**
 * Represents the structure of a las file header version 1.1
 * @author Julien Heurtebize (julienhtbe@gmail.com)
 */

public class LasHeader11 extends LasHeader {

    private int fileSourceId;

    /**
     * 
     * @return <p>This field is a value between 1 and 65,535, inclusive. A value of zero (0) is interpreted to 
    mean that an ID has not been assigned. In this case, processing software is free to assign any valid number.</p>
    <p>Note that this scheme allows a LIDAR project to contain up to 65,535 unique 
    sources. A source can be considered an original flight line or it can be the result of merge and/or 
    extract operations. </p>
     */
    @Override
    public int getFileSourceId() {
        return fileSourceId;
    }

    /**
     * 
     * @return  Day, expressed as an unsigned short, on which this file was created. 
    Day is computed as the Greenwich Mean Time (GMT) day. January 1 is considered day 1. 
     */
    @Override
    public int getFileCreationDayOfYear() {
        return super.getFileCreationDayOfYear();
    }

    public void setFileSourceId(int fileSourceId) {
        this.fileSourceId = fileSourceId;
    }


}
