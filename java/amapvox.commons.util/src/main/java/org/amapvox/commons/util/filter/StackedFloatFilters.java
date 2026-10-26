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
package org.amapvox.commons.util.filter;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 *
 * @author Julien Heurtebize (julienhtbe@gmail.com)
 */
public class StackedFloatFilters implements Filter<Float> {

    public List<CombinedFloatFilter> filters;

    public StackedFloatFilters() {
        filters = new ArrayList();
    }

    public void addFilter(CombinedFloatFilter filter) {
        filters.add(filter);
    }

    public void setFilters(Set<CombinedFloatFilter> newFilters) {

        if (newFilters != null) {
            filters.clear();
            filters.addAll(filters);
        }
    }

    @Override
    public void init() {
        // nothing to do
    }

    /**
     * Do filtering
     *
     * @param value
     * @return true if the value is filtered, false otherwise
     */
    @Override
    public boolean accept(Float value) {

        for (CombinedFloatFilter filter : filters) {
            if (filter.accept(value)) {
                return true;
            }
        }
        return false;
    }

}
