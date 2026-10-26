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

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.CheckBox;
import javafx.scene.layout.VBox;

/**
 * FXML Controller class
 *
 * @author calcul
 */
public class AttributsImporterFrameController extends CustomController implements Initializable {
    
    @FXML
    private VBox vBoxAttributsLayout;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        vBoxAttributsLayout.setSpacing(20);
    }    
    
    public void setAttributsList(String... attributesList){
        
        vBoxAttributsLayout.getChildren().clear();
        
        for(String s : attributesList){
            
            CheckBox cb = new CheckBox(s);
            cb.setSelected(true);
            vBoxAttributsLayout.getChildren().add(cb);
        }
    }
    
    public void setAttributsList(List<String> attributsList){
        
        vBoxAttributsLayout.getChildren().clear();
        
        for(String s : attributsList){
            
            CheckBox cb = new CheckBox(s);
            cb.setSelected(true);
            vBoxAttributsLayout.getChildren().add(cb);
        }
    }
    
    public List<String> getSelectedAttributs(){
        
        List<String> selectedAttributs = new ArrayList<>();
        
        ObservableList<Node> children = vBoxAttributsLayout.getChildren();
        
        for(Node node : children){
            if(((CheckBox)node).isSelected()){
                selectedAttributs.add(((CheckBox)node).getText());
            }
        }
        
        return selectedAttributs;
    }

    @FXML
    private void onActionButtonImport(ActionEvent event) {
        
        if(stage != null){
            stage.close();
        }
    }
}
