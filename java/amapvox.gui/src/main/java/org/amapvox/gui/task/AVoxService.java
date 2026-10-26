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

import java.io.File;
import javafx.concurrent.Service;
import javafx.concurrent.Task;
import org.amapvox.commons.AVoxTask;
import org.amapvox.commons.util.ProcessingAdapter;
import org.amapvox.gui.CfgFile;

/**
 * JavaFX Service associated to AVoxTask
 * 
 * @author Philippe VERLEY (philippe.verley@ird.fr)
 */
public class AVoxService extends Service<File[]> {

    private AVoxTask task;
    private final Class className;
    private final CfgFile file;
    private final int ncpu;

    public AVoxService(Class className, CfgFile file, int ncpu) {
        this.className = className;
        this.file = file;
        this.ncpu = ncpu;
    }

    @Override
    protected Task<File[]> createTask() {
        return new Task() {
            @Override
            protected File[] call() throws Exception {

                task = (AVoxTask) className.getConstructor(File.class, int.class).newInstance(file.getFile(), ncpu);
                task.addProcessingListener(new ProcessingAdapter() {
                    @Override
                    public void processingStepProgress(String progressMsg, long progress, long max) {
                        updateMessage(progressMsg);
                        updateProgress(progress, max);
                    }
                });
                task.init();
                updateMessage(task.getName() + " started...");
                updateTitle(task.getName());
                return task.call();
            }

            @Override
            protected void succeeded() {
                super.succeeded();
                updateMessage(task.getName() + " succeeded");
            }

            @Override
            protected void cancelled() {
                super.cancelled();
                task.setCancelled(true);
                updateMessage(task.getName() + " cancelled");
            }
        };
    }
}
