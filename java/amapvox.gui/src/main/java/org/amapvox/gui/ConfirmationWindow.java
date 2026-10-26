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
package org.amapvox.gui;

import java.util.Optional;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;

/**
 * @author Tristan Muller <tristan.muller@cirad.fr>
 */
public class ConfirmationWindow {
    
    public static Optional<ButtonType> showConfirmation(
            final String headerText, final String title,
            final String contentText) {
        return showAlert(headerText, title, contentText,
                AlertType.CONFIRMATION);
    }
    
    private static Optional<ButtonType> showAlert(final String headerText,
            final String title, final String contentText,
            final AlertType alertType) {

        ButtonType[] buttons;

        if (alertType.equals(AlertType.CONFIRMATION)) {
            buttons = new ButtonType[2];
            buttons[0] = ButtonType.YES;
            buttons[1] = ButtonType.NO;
        } else {
            buttons = new ButtonType[1];
            buttons[0] = ButtonType.OK;
        }

        Alert alert = new Alert(alertType, contentText, buttons);

        alert.setHeaderText(headerText);
        alert.setTitle(title);

        if (alertType.equals(AlertType.CONFIRMATION))
            return alert.showAndWait();
        else {
            alert.show();
            return Optional.empty();
        }
    }
    
}
