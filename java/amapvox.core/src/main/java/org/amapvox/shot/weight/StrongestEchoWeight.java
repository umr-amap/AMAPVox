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
 * Return strongest echo only and discard others. Strongest as maximal intensity
 * return or maximal reflectance return. Nonetheless any available variable can
 * be selected.
 *
 * @author Philippe Verley
 */
public class StrongestEchoWeight extends EchoWeight {

    private String attribute;
    private int[] weight;

    public StrongestEchoWeight(boolean enabled) {
        super(enabled);
    }

    @Override
    public void init(VoxelizationCfg cfg) throws IOException {

        attribute = cfg.getStrongestEchoWeightVariable();
    }

    @Override
    public void setWeight(Shot shot) {

        // get echo attributes (usually intensity of reflectance
        float[] values = new float[shot.echoes.length];
        for (int k = 0; k < values.length; k++) {
            values[k] = shot.echoes[k].getFloat(attribute);
        }

        // every weight set to zero
        weight = new int[values.length];

        // set strongest echo weight to one
        weight[indexMax(values)] = 1;
    }

    private int indexMax(float[] values) {
        int index = -1;
        float max = -1.f * Float.MAX_VALUE;
        for (int i = 0; i < values.length; i++) {
            if (values[i] > max) {
                max = values[i];
                index = i;
            }
        }
        return index;
    }

    @Override
    public double getWeight(Echo echo) {
        return weight[echo.getRank()];
    }

}
