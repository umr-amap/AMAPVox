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
package org.amapvox.viewer3d.event;

import org.amapvox.viewer3d.input.InputKeyListener;
import org.amapvox.viewer3d.input.InputMouseAdapter;

/**
 * Abstract class that describes user input behavior
 * @author Julien Heurtebize (julienhtbe@gmail.com)
 */
public abstract class EventManager {
        
    protected final InputMouseAdapter mouse;
    protected final InputKeyListener keyboard;
    
    protected float mouseScrollSensitivity = 5.0f;
    
    public EventManager(InputMouseAdapter inputMouseAdapter, InputKeyListener inputKeyListener) {
        
        this.mouse = inputMouseAdapter;
        this.keyboard = inputKeyListener;
    }
    
    /**
     * update events
     */
    public abstract void updateEvents();

    public InputMouseAdapter getMouse() {
        return mouse;
    }

    public InputKeyListener getKeyboard() {
        return keyboard;
    }

    public float getMouseScrollSensitivity() {
        return mouseScrollSensitivity;
    }

    public void setMouseScrollSensitivity(float mouseScrollSensitivity) {
        this.mouseScrollSensitivity = mouseScrollSensitivity;
    }
}
