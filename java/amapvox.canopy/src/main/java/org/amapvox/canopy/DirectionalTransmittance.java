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
package org.amapvox.canopy;

import org.amapvox.voxelfile.VoxelFileHeader;
import org.amapvox.voxelfile.VoxelFileReader;
import org.amapvox.voxelfile.VoxelFileVoxel;
import org.amapvox.voxelisation.output.OutputVariable;
import org.amapvox.commons.raytracing.voxel.VoxelManager.Topology;
import org.amapvox.commons.raytracing.voxel.VoxelSpace;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import javax.vecmath.Point3d;
import javax.vecmath.Point3i;
import javax.vecmath.Vector3d;
import org.apache.commons.math3.util.FastMath;
import org.apache.log4j.Logger;

/**
 * Get ray transmittance from a position to a direction into a sampled voxel
 * space.
 *
 * @author main :Jean Dauzat ; co: Julien Heurtebize
 */
public class DirectionalTransmittance {

    private final static Logger LOGGER = Logger.getLogger(DirectionalTransmittance.class);

    private final Point3d min;
    private final Point3d max;

    private final Point3d voxelSize;
    private final Point3i dimension;

    private final VoxelSpace voxelSpace;

    private final DTVoxel voxels[][][];

    private final GTheta direcTrans;

    private boolean toric = false;
    private final static double EPSILON = 0.001;

    private class DTVoxel {

        double pad;
        float groundDistance;
    }

    /**
     * Create new directional transmittance calculator.
     * 
     * @param inputFile voxel file
     * @param padVariable name of pad column in voxel file
     * @param lad type of leaf area distribution
     * @param ladParams optional parameters associated to leaf area distribution
     * 
     * @throws Exception
     */
    public DirectionalTransmittance(File inputFile,
            String padVariable,
            LeafAngleDistribution.Type lad, double... ladParams) throws Exception {

        VoxelFileReader reader = new VoxelFileReader(inputFile);
        VoxelFileHeader header = reader.getHeader();

        min = header.getMinCorner();
        max = header.getMaxCorner();
        dimension = header.getDimension();

        voxelSize = new Point3d();
        voxelSize.x = (max.x - min.x) / (double) dimension.x;
        voxelSize.y = (max.y - min.y) / (double) dimension.y;
        voxelSize.z = (max.z - min.z) / (double) dimension.z;

        LOGGER.debug(header.toString() + "\n");

        direcTrans = new GTheta(new LeafAngleDistribution(lad, ladParams));
        direcTrans.buildTable(180);

        voxelSpace = new VoxelSpace(min, max, dimension, Topology.NON_TORIC_FINITE_BOX_TOPOLOGY);

        //createVoxelTable();
        voxels = new DTVoxel[dimension.x][dimension.y][dimension.z];

        Iterator<VoxelFileVoxel> iterator = reader.iterator();

        int padColumn = reader.findColumn(padVariable);
        if (padColumn < 0) {
            throw new IOException("[directional transmittance] Output variable \"plant area density\" (" + padVariable + ") is missing");
        }
        int groundDistanceColumn = reader.findColumn(OutputVariable.GROUND_DISTANCE);
        if (groundDistanceColumn < 0) {
            throw new IOException("[directional transmittance] Output variable \"ground distance\" is missing");
        }

        while (iterator.hasNext()) {
            VoxelFileVoxel voxel = iterator.next();
            if (voxel != null) {
                voxels[voxel.i][voxel.j][voxel.k] = new DTVoxel();
                voxels[voxel.i][voxel.j][voxel.k].pad = Float.parseFloat(voxel.variables[padColumn]);
                voxels[voxel.i][voxel.j][voxel.k].groundDistance = Float.parseFloat(voxel.variables[groundDistanceColumn]);
            }
        }
    }

    private List<Double> distToVoxelWalls(Point3d origin, Vector3d direction) {

        // point where the ray exits from the top of the bounding box
        double distToTop = (max.z - origin.z) / direction.z;

        List<Double> distances = new ArrayList<>();

        distances.add(distToTop);

        // voxel walls in X
        if (direction.x != 0) {
            double deltaX = min.x - origin.x;
            deltaX -= voxelSize.x * ((int) (deltaX / voxelSize.x));

            if (direction.x > 0) {
                deltaX = voxelSize.x - deltaX;
            }

            double dist = Math.abs(deltaX / direction.x);
            distances.add(dist);

            double dX = Math.abs(voxelSize.x / direction.x);
            while (dist < distToTop) {
                //current distance
                dist += dX;
                distances.add(dist);
            }
        }

        // voyel walls in Y
        if (direction.y != 0) {
            double deltaY = min.y - origin.y;
            deltaY -= voxelSize.y * ((int) (deltaY / voxelSize.y));

            if (direction.y > 0) {
                deltaY = voxelSize.y - deltaY;
            }

            double dist = Math.abs(deltaY / direction.y);
            distances.add(dist);

            double dY = Math.abs(voxelSize.y / direction.y);
            while (dist < distToTop) {
                //current distance
                dist += dY;
                distances.add(dist);
            }
        }

        // vozel walls in Z
        if (direction.z != 0) {
            double deltaZ = min.z - origin.z;
            deltaZ -= voxelSize.z * ((int) (deltaZ / voxelSize.z));

            if (direction.z > 0) {
                deltaZ = voxelSize.z - deltaZ;
            }

            double dist = Math.abs(deltaZ / direction.z);
            distances.add(dist);

            double dZ = Math.abs(voxelSize.z / direction.z);
            while (dist < distToTop) {
                //current distance
                dist += dZ;
                distances.add(dist);
            }
        }

        Collections.sort(distances);

        return distances;
    }

    public double computeTransmittance(Point3d origin, Vector3d direction) {

        List<Double> distances = distToVoxelWalls(origin, direction);

        //we can optimize this by storing the angle value to avoid repeating this for each position
        double directionAngle = FastMath.toDegrees(FastMath.acos(direction.z));

        double dMoy;
        Point3d pMoy;

        double d1 = 0;
        double transmitted = 1;
        for (Double d2 : distances) {
            double pathLength = d2 - d1;
            dMoy = (d1 + d2) / 2.0;
            pMoy = new Point3d(direction);
            pMoy.scale(dMoy);
            pMoy.add(origin);
            pMoy.sub(min);

            int i = (int) Math.floor(pMoy.x / voxelSize.x);
            int j = (int) Math.floor(pMoy.y / voxelSize.y);
            int k = (int) Math.floor(pMoy.z / voxelSize.z);

            if (i < 0 || j < 0 || k < 0 || i >= dimension.x || j >= dimension.y || k >= dimension.z) {

                if (toric) {

                    while (i < 0) {
                        i += dimension.x;
                    }
                    while (j < 0) {
                        j += dimension.y;
                    }
                    while (i >= dimension.x) {
                        i -= dimension.x;
                    }
                    while (j >= dimension.y) {
                        j -= dimension.y;
                    }

                    if (k < 0 || k >= dimension.z) {
                        break;
                    }

                } else {
                    break;
                }
            }

            // crossing unsampled voxel, transmittance cannot be estimated
            if (null == voxels[i][j][k] || Double.isNaN(voxels[i][j][k].pad)) {
                return Double.NaN;
            }

            // Test if current voxel is below the ground level
            if (voxels[i][j][k].groundDistance <= 0.f) {
                transmitted = 0;
            } else {

                double coefficientGTheta = direcTrans.getGThetaFromAngle(directionAngle, true);

                //input transmittance
                //double transmittedBefore = transmitted;
                transmitted *= Math.exp(-coefficientGTheta * voxels[i][j][k].pad * pathLength);

                //output transmittance
                //double transmittedAfter = transmitted;
                //intercepted transmittance
                //double interceptedTrans = transmittedAfter - transmittedBefore;
                //transmitted *= Math.exp(-0.5 * voxels[i][j][k].padBV * pathLength)/*(default coeff)*/;
            }

            if (transmitted <= EPSILON && toric) {
                break;
            }

            d1 = d2;
        }

        return transmitted;
    }

    public Point3d getVoxelSize() {
        return voxelSize;
    }

    public VoxelSpace getVoxelSpace() {
        return voxelSpace;
    }

    public boolean isToric() {
        return toric;
    }

    public void setToric(boolean toric) {
        this.toric = toric;
    }
}
