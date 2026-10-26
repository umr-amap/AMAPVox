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
package org.amapvox.shot.weight;

import java.io.IOException;
import org.amapvox.shot.Echo;
import org.amapvox.shot.Shot;
import org.amapvox.voxelisation.VoxelizationCfg;

/**
 * The weighting function assumes that the size of a target is inversely
 * proportional to the number of returns per emitted pulse.
 *
 * E.g. in case three returns are recorded, each is supposed to account for
 * one-third of the pulse footprint size at the target distance.
 *
 * https://forge.ird.fr/amap/amapvox/-/issues/5
 *
 * @author Philippe Verley
 */
public class EqualEchoWeight extends EchoWeight {

    private double weight;

    public EqualEchoWeight(boolean enabled) {
        super(enabled);
    }

    @Override
    public void setWeight(Shot shot) {
        weight = 1.d / shot.getEchoesNumber();
    }

    @Override
    public double getWeight(Echo echo) {
        return weight;
    }

    @Override
    public void init(VoxelizationCfg cfg) throws IOException {
        // default weight set to 1
        weight = 1.d;
    }

}
