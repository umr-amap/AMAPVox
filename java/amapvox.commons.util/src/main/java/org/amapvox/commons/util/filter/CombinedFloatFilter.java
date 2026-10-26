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

/**
 *
 * @author Julien Heurtebize (julienhtbe@gmail.com)
 */
public class CombinedFloatFilter implements Filter<Float> {

    public final static int AND = 0;
    public final static int OR = 1;

    protected final FloatFilter filter1;
    protected final FloatFilter filter2;
    private final int type;

    public CombinedFloatFilter(FloatFilter filter1, FloatFilter filter2, int type) {

        this.filter1 = filter1;
        this.filter2 = filter2;
        this.type = type;
    }

    @Override
    public void init() {
        // nothing to do
    }

    @Override
    public boolean accept(Float attribut) {

        if (filter2 == null) {
            return filter1.accept(attribut);
        }

        switch (type) {
            case CombinedFloatFilter.AND:
                return filter1.accept(attribut) && filter2.accept(attribut);
            case CombinedFloatFilter.OR:
                return filter1.accept(attribut) || filter2.accept(attribut);
            default:
                return false;
        }
    }

    public FloatFilter getFilter1() {
        return filter1;
    }

    public FloatFilter getFilter2() {
        return filter2;
    }

    public int getType() {
        return type;
    }
}
