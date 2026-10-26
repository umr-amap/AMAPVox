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

import java.util.concurrent.Callable;
import javax.swing.event.EventListenerList;

/**
 *
 * @author Julien Heurtebize
 */
public abstract class CallableTask<T>  extends Process implements Callable<T> {

    private final EventListenerList listeners;

    public CallableTask() {
        this.listeners = new EventListenerList();
    }
    
    @Override
    public abstract T call() throws Exception;
    
    public void addCallableTaskListener(CallableTaskListener taskListener){
        listeners.add(CallableTaskListener.class, taskListener);
    }
    
    public void removeCallableTaskListener(CallableTaskListener taskListener){
        listeners.remove(CallableTaskListener.class, taskListener);
    }
    
    protected void fireCancelled(){
        for(CallableTaskListener listener : listeners.getListeners(CallableTaskListener.class)){
            listener.onCancelled();
        }
    }
    
    protected void fireSucceeded(){
        
        for(CallableTaskListener listener : listeners.getListeners(CallableTaskListener.class)){
            listener.onSucceeded();
        }
    }
}
