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
import org.amapvox.commons.util.filter.FloatFilter;
import org.amapvox.shot.Echo;

/**
 * Filter an echo based attribute values, not operational yet. Refactoring of
 * RxpEchoFilter.java and EchoFilter.java
 *
 * @author Philippe Verley
 */
public class EchoAttributeFilter implements Filter<Echo> {

    private final FloatFilter filter;

    public EchoAttributeFilter(FloatFilter filter) {
        this.filter = filter;
    }

    public FloatFilter getFilter() {
        return filter;
    }

    @Override
    public void init() {
        // nothing to do
    }

    @Override
    public boolean accept(Echo echo) {

        Float value = echo.getFloat(filter.getVariable().toLowerCase());
        
        return (null == value) || filter.accept(value);
    }

}
