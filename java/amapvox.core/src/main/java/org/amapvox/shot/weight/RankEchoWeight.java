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
package org.amapvox.shot.weight;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.stream.IntStream;
import org.amapvox.commons.Matrix;
import org.amapvox.shot.Echo;
import org.amapvox.shot.Shot;
import org.amapvox.voxelisation.VoxelizationCfg;
import org.apache.log4j.Logger;

/**
 * Using intensity in pre-processing stage to estimate the mean target size
 * given the number of returns and the rank of the return.
 *
 * User provides an array with estimated weights
 * https://forge.ird.fr/amap/amapvox/amapvox-legacy/-/work_items/5
 *
 * Supernumerary echoes are discarded
 * https://forge.ird.fr/amap/amapvox/amapvox-legacy/-/work_items/12
 * 
 * Echo weight as fraction
 * https://forge.ird.fr/amap/amapvox/AMAPVox/-/work_items/83
 *
 * @author Philippe Verley
 */
public class RankEchoWeight extends EchoWeight {

    private final static Logger LOGGER = Logger.getLogger(RankEchoWeight.class);

    /**
     * Default echo weights, evenly distributed.
     */
    public final static Matrix DEFAULT_WEIGHT = new Matrix(
            new double[][]{
                {1d, 0d, 0d, 0d, 0d, 0d, 0d},
                {1 / 2d, 1 / 2d, 0d, 0d, 0d, 0d, 0d},
                {1 / 3d, 1 / 3d, 1 / 3d, 0d, 0d, 0d, 0d},
                {1 / 4d, 1 / 4d, 1 / 4d, 1 / 4d, 0d, 0d, 0d},
                {1 / 5d, 1 / 5d, 1 / 5d, 1 / 5d, 1 / 5d, 0d, 0d},
                {1 / 6d, 1 / 6d, 1 / 6d, 1 / 6d, 1 / 6d, 1 / 6d, 0d},
                {1 / 7d, 1 / 7d, 1 / 7d, 1 / 7d, 1 / 7d, 1 / 7d, 1 / 7d}}
    );

    private double[][] weightTable;

    private int cachedShotIndex = -1;

    public RankEchoWeight(boolean enabled) {
        super(enabled);
    }

    @Override
    public void init(VoxelizationCfg cfg) throws IOException {

        // echo weighting table with security check to ensure values <= 1
        weightTable = cfg.getRankEchoWeightMatrix().getData();
        for (int i = 0; i < weightTable.length; i++) {
            for (int j = 0; j < weightTable[i].length; j++) {
                if (!Double.isNaN(weightTable[i][j])) {
                    BigDecimal w = BigDecimal.valueOf(weightTable[i][j]);
                    if (w.compareTo(BigDecimal.ONE) > 0) {
                        throw new IOException("[Echo weight]" + " Inconsistent echo weighting table with values greater than one. Please fix it in the configuration file.");
                    }
                }
                if (sum(weightTable[i]).compareTo(BigDecimal.ONE) > 0) {
                    throw new IOException("[Echo weight]" + " Inconsistent echo weighting table. Cumulated values at line " + (i + 1) + " greater than one. " + Arrays.toString(weightTable[i]));
                }
            }
        }

    }

    private BigDecimal sum(double[] array) {

        BigDecimal sum = BigDecimal.ZERO;
        for (double d : array) {
            if (!Double.isNaN(d)) {
                sum = sum.add(BigDecimal.valueOf(d));
            }
        }
        return sum;
    }

    @Override
    public void setWeight(Shot shot) {
        // nothing to do
    }

    @Override
    public double getWeight(Echo echo) {

        int nEcho = echo.getShot().getEchoesNumber();
        int rank = echo.getRank();

        // handles shots whith more echoes than weights provided in the weight matrix
        if (nEcho > weightTable.length) {

            // only warns once
            if (echo.getShot().index != cachedShotIndex) {
                cachedShotIndex = echo.getShot().index;
                StringBuilder msg = new StringBuilder();
                int[] discardedEchoRank = IntStream.range(weightTable.length + 1, nEcho + 1).toArray();
                msg.append("Shot ")
                        .append(cachedShotIndex)
                        .append(" contains more echoes (")
                        .append(nEcho)
                        .append(") than rows in the weight matrix (")
                        .append(weightTable.length)
                        .append("). Supernumerary echoes ")
                        .append(Arrays.toString(discardedEchoRank))
                        .append(" will be discarded.");
                LOGGER.warn(msg.toString());
            }

            // ignore supernumerary echoes, let's put a zero weight, they will
            // not be processed anyhow
            if (rank >= weightTable.length) {
                return 0.d;
            }

            // top number of returns and return number to the length of the weight matrix
            nEcho = weightTable.length;
        }

        return nEcho > 0 ? weightTable[nEcho - 1][rank] : 1.d;
    }

}
