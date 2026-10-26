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

import org.amapvox.commons.util.filter.Filter;
import org.amapvox.shot.Shot;
import java.util.Random;

/**
 * This filter decimates a fraction of the shots randomly given a decimation
 * rate.
 *
 * @author Philippe Verley
 */
public class ShotDecimationFilter implements Filter<Shot> {

    private final float decimationFactor;
    private final Random rd;

    public ShotDecimationFilter(float decimationFactor) {
        this.decimationFactor = decimationFactor;
        rd = new Random();
    }

    @Override
    public void init() throws Exception {
        // nothing to do
    }

    @Override
    public boolean accept(Shot shot) {
        return rd.nextFloat() >= decimationFactor;
    }

    public float getDecimationFactor() {
        return decimationFactor;
    }
}
