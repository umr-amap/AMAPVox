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
package org.amapvox.commons.util;

import javax.swing.event.EventListenerList;

/**
 *
 * @author Julien Heurtebize (julienhtbe@gmail.com)
 */
public abstract class Process{
    
    private final EventListenerList listeners= new EventListenerList();
    
    public void fireProgress(String progressMsg, long progress, long max){
        
        for(ProcessingListener listener :listeners.getListeners(ProcessingListener.class)){

            listener.processingStepProgress(progressMsg, progress, max);
        }
    }
    
    public void fireFinished(float duration){
        
        for(ProcessingListener listener :listeners.getListeners(ProcessingListener.class)){
            
            listener.processingFinished(duration);
        }
    }
    
    public void addProcessingListener(ProcessingListener listener){
        listeners.add(ProcessingListener.class, listener);
    }
    
    public void removeProcessingListener(ProcessingListener listener){
        listeners.remove(ProcessingListener.class, listener);
    }
}
