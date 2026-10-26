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
 *
 * @author Julien Heurtebize (julienhtbe@gmail.com)
 */
public class VariableLengthRecord {
    
    private int reserved;
    private String userID;
    private int recordID;
    private int recordLengthAfterHeader;
    private String description;

    public void setReserved(int reserved) {
        this.reserved = reserved;
    }

    public void setUserID(char[] userID) {
        this.userID = String.valueOf(userID);
    }

    public void setRecordID(int recordID) {
        this.recordID = recordID;
    }

    public void setRecordLengthAfterHeader(int recordLengthAfterHeader) {
        this.recordLengthAfterHeader = recordLengthAfterHeader;
    }

    public void setDescription(char[] description) {
        this.description = String.valueOf(description);
    }

    public int getReserved() {
        return reserved;
    }

    public String getUserID() {
        return userID;
    }

    public int getRecordID() {
        return recordID;
    }

    public int getRecordLengthAfterHeader() {
        return recordLengthAfterHeader;
    }

    public String getDescription() {
        return description;
    }
}
