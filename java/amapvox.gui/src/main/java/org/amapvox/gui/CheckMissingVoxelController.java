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

import org.amapvox.commons.util.LineCount;
import org.amapvox.voxelfile.VoxelFileHeader;
import org.amapvox.voxelfile.VoxelFileReader;
import java.io.File;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.concurrent.Service;
import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;

/**
 *
 * @author pverley
 */
public class CheckMissingVoxelController implements Initializable, ChangeListener<String> {

    @FXML
    private HBox hboxMissingVoxel;
    @FXML
    private Label labelMessage;
    @FXML
    private Label labelCheckResult;
    @FXML
    ProgressIndicator progressIndicator;

    private Service<Boolean> service;
    private File voxFile;

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        hboxMissingVoxel.setManaged(false);
        hboxMissingVoxel.setVisible(false);

        ImageView errorImageView = new ImageView(new Image(getClass().getResource("/org/amapvox/gui/fxml/icons/error.png").toExternalForm()));
        errorImageView.setPreserveRatio(true);
        errorImageView.setFitHeight(16);

        ImageView validImageView = new ImageView(new Image(getClass().getResource("/org/amapvox/gui/fxml/icons/valid.png").toExternalForm()));
        validImageView.setPreserveRatio(true);
        validImageView.setFitHeight(16);

        ImageView warningImageView = new ImageView(new Image(getClass().getResource("/org/amapvox/gui/fxml/icons/warning.png").toExternalForm()));
        warningImageView.setPreserveRatio(true);
        warningImageView.setFitHeight(16);

        // new check missing voxel service
        service = new Service() {
            @Override
            protected Task createTask() {
                return new CheckMissingVoxelTask();
            }
        };
        // property binding
        progressIndicator.visibleProperty().bind(service.runningProperty());
        progressIndicator.managedProperty().bind(service.runningProperty());
        // on succeeded
        service.setOnSucceeded(workerStateEvent -> {
            boolean missingVoxel = service.getValue();
            labelMessage.setText(missingVoxel
                    ? "Missing voxels in " + voxFile.getName() + ". Post-processing analysis might be inconsistent."
                    : "No missing voxels in " + voxFile.getName() + ". You can carry-on with post-processing analysis.");
            labelCheckResult.setManaged(true);
            labelCheckResult.setVisible(true);
            labelCheckResult.setGraphic(missingVoxel ? warningImageView : validImageView);
        });
        // on failed
        service.setOnFailed(workerStateEvent -> {
            labelCheckResult.setManaged(true);
            labelCheckResult.setVisible(true);
            labelCheckResult.setGraphic(errorImageView);
            labelMessage.setText("Failed to check for missing voxels in " + voxFile.getName() + " (" + service.getException().getMessage() + ")");
        });
    }

    @Override
    public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
        if (null != newValue && !newValue.isEmpty()) {
            voxFile = new File(newValue);
            labelMessage.setText("Looking for missing voxels in " + voxFile.getName());
            hboxMissingVoxel.setManaged(true);
            hboxMissingVoxel.setVisible(true);
            labelCheckResult.setManaged(false);
            labelCheckResult.setVisible(false);
            service.restart();
        } else {
            hboxMissingVoxel.setManaged(false);
            hboxMissingVoxel.setVisible(false);
        }
    }

    class CheckMissingVoxelTask extends Task<Boolean> {

        @Override
        protected Boolean call() throws Exception {
            //Thread.sleep(2000);
            VoxelFileHeader header = new VoxelFileReader(voxFile).getHeader();
            int nvoxel = header.getDimension().x * header.getDimension().y * header.getDimension().z;
            int nline = LineCount.count(voxFile.getAbsolutePath());
            // coarse check
            return nvoxel != (nline - header.getNLine());
        }
    }

}
