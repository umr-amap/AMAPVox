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
package org.amapvox.viewer3d.object.scene;

import org.amapvox.commons.util.ColorGradient;
import org.amapvox.commons.math.util.Statistic;
import gnu.trove.list.array.TFloatArrayList;
import java.awt.Color;
import org.apache.commons.math3.stat.Frequency;

/**
 *
 * @author Julien Heurtebize
 */
public class ScalarField {
    
    private final Statistic statistic;
    private ColorGradient colorGradient;
    private final TFloatArrayList values;
    private final String name;
    
    private final Frequency f;
    public long[] histogramFrequencyCount;
    public double[] histogramValue;
    
    public boolean hasColorGradient;
            
    public ScalarField(String name) {
        
        this.name = name;
        values = new TFloatArrayList();
        statistic = new Statistic();
        colorGradient = new ColorGradient(0, 0);
        hasColorGradient = true;
        f = new Frequency();
    }
    
    public void addValue(float value){
        values.add(value);
        statistic.addValue(value);
    }
    
    public float getValue(int index){
        
        return values.get(index);
    }
    
    public Color getColor(int index){
        
        colorGradient.setMinValue((float) statistic.getMinValue());
        colorGradient.setMaxValue((float) statistic.getMaxValue());
        
        return colorGradient.getColor(values.get(index));
    }

    public void setColorGradient(ColorGradient colorGradient) {
        this.colorGradient = colorGradient;
    }
    
    public void setGradientColor(Color[] color) {
        this.colorGradient.setGradientColor(color);
    }
    
    public int getNbValues(){
        return values.size();
    }

    public String getName() {
        return name;
    }

    public Statistic getStatistic() {
        return statistic;
    }
    
    public void buildHistogram(){
        
        for(int i=0;i< values.size();i++){
            float value = values.get(i);
            f.addValue(Double.valueOf(value).longValue());
        }
        
        double minValue = statistic.getMinValue();
        double maxValue = statistic.getMaxValue();
        
        double width = maxValue - minValue;
        double step = width / 18.0d;
        
        histogramValue = new double[19];
        histogramFrequencyCount = new long[19];
        
        int i=0;
        
        try{
            for(double d = minValue ; d <= maxValue ; d += step){
            
            if(i < histogramValue.length){
                    histogramFrequencyCount[i] = f.getCumFreq(Double.valueOf(d + step).longValue()) - f.getCumFreq(Double.valueOf(d).longValue());
                    histogramValue[i] = d;
                }

                i++;
            }
        }catch(Exception e){
            
        }
        
    }
    
    
}
