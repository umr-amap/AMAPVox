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

import static org.amapvox.commons.util.filter.CombinedFloatFilter.AND;

/**
 *
 * @author calcul
 */
public class CombinedFilterItem extends CombinedFloatFilter {

    private final boolean display;
    private final String scalarField;

    public CombinedFilterItem(String scalarField, boolean display, FloatFilter filter1, FloatFilter filter2, int type) {
        super(filter1, filter2, type);

        this.display = display;
        this.scalarField = scalarField;
    }

    @Override
    public String toString() {
        
        if(filter2 == null){
            return (display ? "Display" : "Don't display") + " " + scalarField + " " + ("equals to ") +filter1.getValue();
        }else{
            return (display ? "Display" : "Don't display") + " " + scalarField + " " + filter1.getConditionString() + " " + filter1.getValue() + " and " +
                filter2.getConditionString() + " " + filter2.getValue();
        }

        /*return (display ? "Display" : "Don't display") + " "
                + scalarField + " " + filter2 == null ? ("equals to ") +
                filter1.getValue() : 
                filter1.getConditionString() + " " + filter1.getValue() + " and " +
                filter2.getConditionString() + " " + filter2.getValue();*/
    }

    public static void main(String[] args) {

        CombinedFilterItem item = new CombinedFilterItem("pad", true, new FloatFilter("x", 5, FloatFilter.EQUAL), null, AND);

        System.out.println(item.toString());
    }

    public boolean isDisplay() {
        return display;
    }

    public String getScalarField() {
        return scalarField;
    }
}


