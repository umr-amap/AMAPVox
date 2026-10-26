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
package org.amapvox.commons.math.util;

/**
 *
 * @author calcul
 */
public class Statistic {
    
    private double minValue;
    private double maxValue;
    private double mean;
    private double sum;
    private int nbValues;
    private int nbNaNValues;
    private int nbInfiniteValues;
    
    private boolean firstValue = true;

    public Statistic() {
        sum = 0;
    }
    
    public void addValue(double value){
        
        if(Double.isNaN(value)){
            nbNaNValues++;
        }else if(Double.isInfinite(value)){
            nbInfiniteValues++;
        }else{
            if(firstValue){
            
                minValue = value;
                maxValue = value;
            }else{
                minValue= Double.min(minValue, value);
                maxValue = Double.max(maxValue, value);
            }

            sum += value;
            nbValues++;

            firstValue = false;
        }
    }

    public double getMinValue() {
        return minValue;
    }

    public void setMinValue(double minValue) {
        this.minValue = minValue;
    }

    public double getMaxValue() {
        return maxValue;
    }

    public void setMaxValue(double maxValue) {
        this.maxValue = maxValue;
    }
    
    public double getMean(){
        return sum / nbValues;
    }

    public double getSum() {
        return sum;
    }

    public int getNbNaNValues() {
        return nbNaNValues;
    }

    public int getNbInfiniteValues() {
        return nbInfiniteValues;
    }

    public int getNbValues() {
        return nbValues;
    }
    
    public int getNbTotalValues() {
        return (nbValues+nbInfiniteValues+nbNaNValues);
    }
}
