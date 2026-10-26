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

import org.amapvox.commons.javafx.io.FileChooserContext;
import java.io.File;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.DragEvent;
import javafx.scene.input.Dragboard;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author Julien Heurtebize
 */
public class FileChooserTextFieldController<T> implements Initializable {

    @FXML
    private Label label;
    @FXML
    private TextField textFieldFile;
    @FXML
    private Button buttonOpenFile;
    
    private T selectedObject;
    
    private final FileChooserContext fileChooser = new FileChooserContext();
    private final Stage stage = new Stage();
    
    public enum Mode{
        
        SAVE((short)0),
        OPEN((short)1),
        OPEN_MULTIPLE((short)2);
        
        private short mode;
        
        private Mode(short mode){
            this.mode = mode;
        }
    }
    
    private Mode mode = Mode.OPEN;

    public void setMode(Mode mode) {
        this.mode = mode;
    }

    public Label getLabel() {
        return label;
    }
    
    public void setSelectedObject(T o){
        textFieldFile.setText(o.toString());
        this.selectedObject = o;
    }

    public TextField getTextFieldFile() {
        return textFieldFile;
    }

    public Button getButtonOpenFile() {
        return buttonOpenFile;
    }

    public FileChooserContext getFileChooser() {
        return fileChooser;
    }

    public T getSelectedObject() {
        return selectedObject;
    }

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        textFieldFile.setOnDragOver(DragAndDropHelper.dragOverEvent);
        textFieldFile.setOnDragDropped((DragEvent event)
                -> {
            Dragboard db = event.getDragboard();
            boolean success = false;
            if (db.hasFiles() && db.getFiles().size() == 1) {
                success = true;
                for (File file : db.getFiles()) {
                    if (file != null) {
                        textFieldFile.setText(file.getAbsolutePath());
                    }
                }
            }
            event.setDropCompleted(success);
            event.consume();
        });
    }    

    @FXML
    private void onActionButtonOpenFile(ActionEvent event) {
        
        switch (mode) {
            case OPEN:
                File selectedInputFile = fileChooser.showOpenDialog(stage);
                
                if(selectedInputFile != null){
                    textFieldFile.setText(selectedInputFile.getAbsolutePath());
                }
                
                break;
            case OPEN_MULTIPLE:
                List<File> selectedFiles = fileChooser.showOpenMultipleDialog(stage);
                
                if(selectedFiles != null){
                    StringBuilder sb = new StringBuilder();
                    for (File selectedFile : selectedFiles) {
                        sb.append(selectedFile.getAbsolutePath()).append(";");
                    }
                    textFieldFile.setText(sb.toString());
                }
                
                break;
            case SAVE:
                File selectedOutputFile = fileChooser.showSaveDialog(stage);
                
                if(selectedOutputFile != null){
                    textFieldFile.setText(selectedOutputFile.getAbsolutePath());
                }
                break;
            default:
                break;
        }
        
    }
}
