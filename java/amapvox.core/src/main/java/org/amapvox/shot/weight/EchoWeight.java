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
 * Abstract class for defining echo weight functions.
 * 
 * @author Philippe Verley
 */
public abstract class EchoWeight {
    
    private boolean enabled;
    
    public EchoWeight(boolean enabled) {
        this.enabled = enabled;
    }
    
    abstract public void init(VoxelizationCfg cfg) throws IOException;

    abstract public void setWeight(Shot shot);

    abstract public double getWeight(Echo echo);
    
    public boolean isEnabled() {
        return enabled;
    }
    
    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

}
