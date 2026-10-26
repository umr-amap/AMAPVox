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
package org.amapvox.gui.task;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.concurrent.Service;

/**
 *
 * @author calcul
 */
public class TaskElementExecutor {
    
    private final Deque<TaskElement> stack;
    private final int nbCores;
    private SimpleIntegerProperty numberOfCurrentTaskRunning;
    
    public TaskElementExecutor(int nbCores, List<TaskElement> taskElements){
        
        this.nbCores = nbCores;
        
        stack = new ArrayDeque<>();
        
        for(TaskElement element : taskElements){
            stack.add(element);
        }
    }
    
    private void executeNextTask(){
        
        if(!stack.isEmpty()){
            
            TaskElement taskElement = stack.pop();
            
            if(taskElement.getButtonType() == TaskElement.ButtonType.CANCEL){ //Task is already running
                numberOfCurrentTaskRunning.set(numberOfCurrentTaskRunning.getValue()-1);
                executeNextTask();
            }else{
                numberOfCurrentTaskRunning.set(numberOfCurrentTaskRunning.getValue()+1);
                
                taskElement.addTaskListener(new TaskAdapter() {
                    @Override
                    public void onSucceeded(Service service) {
                        numberOfCurrentTaskRunning.set(numberOfCurrentTaskRunning.getValue()-1);
                        executeNextTask();
                    }

                    @Override
                    public void onCancelled() {
                        numberOfCurrentTaskRunning.set(numberOfCurrentTaskRunning.getValue()-1);
                        executeNextTask();
                    }

                    @Override
                    public void onFailed(Throwable ex) {
                        numberOfCurrentTaskRunning.set(numberOfCurrentTaskRunning.getValue()-1);
                        executeNextTask();
                    }
                });

                taskElement.startTask();
            }
            
        }
        
    }
    
    public void execute(){
        
        numberOfCurrentTaskRunning = new SimpleIntegerProperty(0);
     
        while(!stack.isEmpty() && (numberOfCurrentTaskRunning.getValue() < nbCores)){
            
            executeNextTask();            
        }
    }
}
