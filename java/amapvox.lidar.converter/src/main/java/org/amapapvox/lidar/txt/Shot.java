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
package org.amapapvox.lidar.txt;

/**
 *
 * @author Julien Heurtebize (julienhtbe@gmail.com)
 */
public class Shot{
    
    private int id;
    
    private double xOrigin;
    private double yOrigin;
    private double zOrigin;
    
    private double xDirection;
    private double yDirection;
    private double zDirection;
    
    private Echo[] echoes;

    public Shot(int id, double xOrigin, double yOrigin, double zOrigin, double xDirection, double yDirection, double zDirection, Echo... echoes) {
        this.id = id;
        this.xOrigin = xOrigin;
        this.yOrigin = yOrigin;
        this.zOrigin = zOrigin;
        this.xDirection = xDirection;
        this.yDirection = yDirection;
        this.zDirection = zDirection;
        this.echoes = echoes;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Echo[] getEchoes() {
        return echoes;
    }
    
    public void setOrigin(double x, double y, double z){
        this.xOrigin = x;
        this.yOrigin = y;
        this.zOrigin = z;
    }

    public void setXOrigin(double xOrigin) {
        this.xOrigin = xOrigin;
    }

    public double getXOrigin() {
        return xOrigin;
    }

    public void setYOrigin(double yOrigin) {
        this.yOrigin = yOrigin;
    }

    public double getYOrigin() {
        return yOrigin;
    }

    public void setZOrigin(double zOrigin) {
        this.zOrigin = zOrigin;
    }

    public double getZOrigin() {
        return zOrigin;
    }
    
    public void setDirection(double x, double y, double z){
        this.xDirection = x;
        this.yDirection = y;
        this.zDirection = z;
    }

    public double getXDirection() {
        return xDirection;
    }

    public void setXDirection(double xDirection) {
        this.xDirection = xDirection;
    }

    public double getYDirection() {
        return yDirection;
    }

    public void setYDirection(double yDirection) {
        this.yDirection = yDirection;
    }

    public double getZDirection() {
        return zDirection;
    }

    public void setZDirection(double zDirection) {
        this.zDirection = zDirection;
    }

    public int getNbEchoes() {
        return echoes.length;
    }
}
