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
import java.util.ArrayList;
import java.util.List;
import org.amapvox.shot.Echo;

/**
 *
 * @author pverley
 */
public class ClassifiedPointFilter implements Filter<Echo> {

    private final List<Integer> classifiedPointsToDiscard;

    public ClassifiedPointFilter(List<Integer> classifiedPointsToDiscard) {

        this.classifiedPointsToDiscard = new ArrayList<>();
        if (null != classifiedPointsToDiscard) {
            this.classifiedPointsToDiscard.addAll(classifiedPointsToDiscard);
        }
    }

    public List<Integer> getClasses() {
        return classifiedPointsToDiscard;
    }

    @Override
    public void init() {
        // nothing to do
    }

    @Override
    public boolean accept(Echo echo) {
        
        Integer classification = echo.getInteger("classification");
            
        return (null == classification) || (!classifiedPointsToDiscard.contains(classification));
    }

}
