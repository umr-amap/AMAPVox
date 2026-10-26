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
package org.amapvox.lidar.gui;

import org.amapvox.lidar.commons.LidarScan;
import org.amapvox.lidar.commons.LidarProjectReader;
import org.amapvox.lidar.riegl.RSPReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import javafx.scene.control.CheckBoxTreeItem;

/**
 *
 * @author calcul
 */
public class RiscanProjectExtractor extends LidarProjectExtractor {

    private void setSelected(boolean selected, String s) {

        controller.getRoot().getChildren().stream()
                .forEach(treeItem -> ((CheckBoxTreeItem) treeItem).setSelected(treeItem.getValue().getFile().getName().contains(s) ? selected : !selected));
    }

    @Override
    public void onSucceeded(List<LidarScan> scans) {
        
        // append FULL & MON menu item to selection menu button
        controller.getSelectMenuButton().addMenuItem("FULL", event -> setSelected(false, "mon"));
        controller.getSelectMenuButton().addMenuItem("MON", event -> setSelected(true, "mon"));

        super.onSucceeded(scans);

        boolean fullAndMonDefined = scans.stream().anyMatch(scan -> scan.getFile().getName().contains("mon"))
                && !scans.stream().allMatch(scan -> scan.getFile().getName().contains("mon"));

        if (fullAndMonDefined) {
            controller.getSelectMenuButton().getMenuItem("FULL").setDisable(false);
            controller.getSelectMenuButton().getMenuItem("MON").setDisable(false);
            // perform first click to disable MON file
            controller.getSelectMenuButton().getMenuItem("FULL").fire();
        } else {
            controller.getSelectMenuButton().getMenuItem("FULL").setDisable(true);
            controller.getSelectMenuButton().getMenuItem("MON").setDisable(true);
        }
    }

    @Override
    public LidarProjectReader getReader(File file) throws FileNotFoundException, IOException {
        return new RSPReader(file);
    }
}
