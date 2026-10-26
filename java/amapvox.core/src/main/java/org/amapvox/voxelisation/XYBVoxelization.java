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
package org.amapvox.voxelisation;

import org.amapvox.commons.util.IteratorWithException;
import org.amapvox.shot.Shot;
import org.amapvox.lidar.faro.XYBIterator;
import org.amapvox.lidar.faro.XYBScan;
import org.amapvox.lidar.gridded.LDoublePoint;
import org.amapvox.lidar.gridded.LPoint;
import javax.vecmath.Point3d;
import javax.vecmath.Vector3d;
import org.apache.log4j.Logger;

/**
 *
 * @author pverley
 */
public class XYBVoxelization extends AbstractVoxelization {
    
    private final static Logger LOGGER = Logger.getLogger(XYBVoxelization.class);

    public XYBVoxelization(VoxelizationTask task, VoxelizationCfg cfg, int iscan) {
        super(task, cfg, iscan);
    }

    @Override
    public String getName() {
        return "Voxelisation (XYB)";
    }

    @Override
    public Object call() throws Exception {

        // XYB scan
        XYBScan xybScan = new XYBScan(getLidarScan().getFile());
        xybScan.open();
        
        LOGGER.warn(logHeader() + " XYB reader does not handle empty shot reconstruction. Your XYB file should be preprocessed so as to include empty shots with \"fake points\" beyond voxel space.");
        
        // XYB iterator
        XYBIterator xybIterator = (XYBIterator) xybScan.iterator();
        Point3d origin = xybIterator.getHeader().getScannerPosition();
        Point3d t_origin = new Point3d(origin);
        transformation.transform(t_origin);

        // Shot iterator
        IteratorWithException<Shot> shotIterator = new IteratorWithException<>() {

            private int index = 0;

            @Override
            public boolean hasNext() {
                return xybIterator.hasNext();
            }

            @Override
            public Shot next() throws Exception {

                LPoint point = xybIterator.next();
                Point3d hit = new Point3d(
                        ((LDoublePoint) point).x,
                        ((LDoublePoint) point).y,
                        ((LDoublePoint) point).z);
                // distance origin/hit
                double[] ranges = new double[]{origin.distance(hit)};
                // shot direction
                Vector3d direction = new Vector3d(hit);
                direction.sub(origin);
                direction.normalize();
                transformation.transform(direction);
                return new Shot(index++, t_origin, direction, ranges);
            }
        };

        int nshot = xybIterator.getHeader().getNZenith() * xybIterator.getHeader().getNAzimuth();
        voxelization.voxelization(shotIterator, nshot);

        fireSucceeded();

        return null;
    }
}
