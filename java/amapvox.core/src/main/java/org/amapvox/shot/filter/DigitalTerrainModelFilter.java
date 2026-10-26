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
package org.amapvox.shot.filter;

import org.amapvox.commons.raster.asc.Raster;
import org.amapvox.commons.util.filter.Filter;
import org.amapvox.shot.Echo;

/**
 *
 * @author pverley
 */
public class DigitalTerrainModelFilter implements Filter<Echo> {

    private final float minDistance;
    private Raster dtm;

    public DigitalTerrainModelFilter(float minDistance) {
        this.minDistance = minDistance;
    }

    @Override
    public void init() throws Exception {
        // nothing to do
        // dtm is loaded once by DigitalTerrainModelManager
    }

    public void setDTM(Raster dtm) {
        this.dtm = dtm;
    }

    public float getMinDistance() {
        return minDistance;
    }

    @Override
    public boolean accept(Echo echo) throws Exception {

        double distanceToGround = echo.getLocation().z - dtm.getSimpleHeight((float) echo.getLocation().x, (float) echo.getLocation().y);
        return distanceToGround >= minDistance;
    }

}
