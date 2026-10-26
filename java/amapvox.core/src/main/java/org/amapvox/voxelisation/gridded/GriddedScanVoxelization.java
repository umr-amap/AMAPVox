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
package org.amapvox.voxelisation.gridded;

import java.io.File;
import org.amapvox.voxelisation.AbstractVoxelization;
import org.amapvox.commons.util.IteratorWithException;
import org.amapvox.shot.Shot;
import org.amapvox.voxelisation.VoxelizationTask;
import org.amapvox.voxelisation.VoxelizationCfg;
import org.amapvox.lidar.gridded.GriddedPointScan;
import org.apache.log4j.Logger;

/**
 *
 * @author pverley
 */
public abstract class GriddedScanVoxelization extends AbstractVoxelization {

    private final Logger LOGGER = Logger.getLogger(GriddedScanVoxelization.class);

    public GriddedScanVoxelization(VoxelizationTask task, VoxelizationCfg cfg, int iscan) {
        super(task, cfg, iscan);
    }

    abstract GriddedPointScan newGriddedScan(File file);

    @Override
    public Object call() throws Exception {

        LOGGER.info(logHeader() + " Point cloud extraction started");

        GriddedPointScan gpScan = null;
        GriddedScanShotExtractor shotExtractor = null;
        try {
            gpScan = newGriddedScan(getLidarScan().getFile());
            gpScan.open();

            shotExtractor = new GriddedScanShotExtractor(gpScan, transformation, logHeader());
            shotExtractor.init();

            IteratorWithException<Shot> it = shotExtractor.iterator();

            voxelization.voxelization(it, gpScan.getHeader().getNZenith() * gpScan.getHeader().getNAzimuth());

            fireSucceeded();

            return null;
        } finally {
            if (shotExtractor != null) {
                shotExtractor.releaseMemory();
            }
            if (gpScan != null) {
                gpScan.releaseMemory();
            }
        }

    }

}
