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

import java.io.File;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.HBox;

/**
 * FXML Controller class
 *
 * @author Julien Heurtebize
 */
public class EditableListViewController<T> implements Initializable {

    @FXML
    private HBox hboxButtons;
    @FXML
    private ListView<T> listViewItems;
    @FXML
    private MenuItem buttonSelectAll;
    @FXML
    private MenuItem buttonSelectNone;
    @FXML
    private Button buttonRemoveItemFromListView;
    @FXML
    private Button buttonAddItemToListView;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
    }

    public ListView<T> getListViewItems() {
        return listViewItems;
    }

    public HBox getHboxButtons() {
        return hboxButtons;
    }   

    public MenuItem getButtonSelectAll() {
        return buttonSelectAll;
    }

    public MenuItem getButtonSelectNone() {
        return buttonSelectNone;
    }

    public Button getButtonRemoveItemFromListView() {
        return buttonRemoveItemFromListView;
    }

    public Button getButtonAddItemToListView() {
        return buttonAddItemToListView;
    }

    @FXML
    private void onActionMenuItemSelectAll(ActionEvent event) {
        listViewItems.getSelectionModel().selectAll();
    }

    @FXML
    private void onActionMenuItemSelectNone(ActionEvent event) {
        listViewItems.getSelectionModel().clearSelection();
    }

    @FXML
    private void onActionButtonRemoveItemFromListView(ActionEvent event) {
        ObservableList<T> selectedItems = listViewItems.getSelectionModel().getSelectedItems();
        listViewItems.getItems().removeAll(selectedItems);
    }

}
