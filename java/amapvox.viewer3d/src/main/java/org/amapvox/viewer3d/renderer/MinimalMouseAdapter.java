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
package org.amapvox.viewer3d.renderer;

import com.jogamp.newt.event.MouseAdapter;
import com.jogamp.newt.event.MouseEvent;
import com.jogamp.opengl.util.FPSAnimator;

/**
 * Handle 3d view non-dynamic draw
 * @author Julien Heurtebize
 */
public class MinimalMouseAdapter extends MouseAdapter{

    private final FPSAnimator animator;
    private boolean dynamicDraw;
    
    public MinimalMouseAdapter(FPSAnimator animator, boolean dynamicDraw) {
        this.animator = animator;
        this.dynamicDraw = dynamicDraw;
    }
    
    @Override
    public void mouseClicked(MouseEvent me) {
        
        if(animator.isPaused()){
            animator.resume();
        }
        
        if(me.getButton() == MouseEvent.BUTTON2){
            
            if(animator.isPaused()){
                animator.resume();
            }else{
                if(!dynamicDraw){
                    animator.pause();
                }
            }
            
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
         if(animator.isPaused()){
            animator.resume();
        }
    }

    @Override
    public void mouseReleased(MouseEvent me) {
        
        if(!animator.isPaused() && !dynamicDraw){
            animator.pause();
        }
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        if(animator.isPaused()){
            animator.resume();
        }
    }

    @Override
    public void mouseWheelMoved(MouseEvent e) {
        if(animator.isPaused()){
            animator.resume();
        }
    }

    public boolean isDynamicDraw() {
        return dynamicDraw;
    }

    public void setDynamicDraw(boolean dynamicDraw) {
        this.dynamicDraw = dynamicDraw;
    }
    
}
