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
package org.amapvox.canopy.analyzer;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/**
 *
 * @author calcul
 */
public class LAI2200 extends CanopyAnalyzerSensor {

    public LAI2200(boolean[] masked) {

        super(
                new Ring(12.3f, 0, 7, masked[0], 0.041f, 0.033f),
                new Ring(28.6f, 16.7f, 23, masked[1], 0.131f, 0.097f),
                new Ring(43.4f, 32.4f, 38, masked[2], 0.201f, 0.127f),
                new Ring(58.1f, 47.3f, 53, masked[3], 0.290f, 0.141f),
                new Ring(74.1f, 62.3f, 68, masked[4], 0.337f, 0.102f));
    }

    @Override
    public void writeOutput(File outputFile) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {

            /**
             * ***write header****
             */
            writer.write("LAI_File\t" + outputFile.getName() + "\n");
            writer.write("Version\t" + "1.0.0" + "\n");

            DateFormat dateFormat = new SimpleDateFormat("yyyyMMdd HH:mm:ss");
            writer.write("Date\t" + dateFormat.format(Calendar.getInstance().getTime()) + "\n");

            //leaf area index
            writer.write("LAI\t" + LAI + "\n");

            //standard error lai
            writer.write("SEL\t" + Float.NaN + "\n");

            //apparent clumping factor
            writer.write("ACF\t" + acf + "\n");

            //diffuse non-interceptance
            writer.write("DIFN\t" + Float.NaN + "\n");

            //mean tilt angle
            writer.write("MTA\t" + Float.NaN + "\n");

            //standard error MTA
            writer.write("SEM\t" + Float.NaN + "\n");

            //number of pairs of above and below observations that were included in the calculation
            writer.write("SMP\t" + Float.NaN + "\n");

            /**
             * ***write statistics****
             */
            String maskLine = "",
                    anglesLine = "",
                    avgTransLine = "",
                    acfsLine = "",
                    cntcLine = "",
                    stddevLine = "",
                    distsLine = "",
                    gapsLine = "";

            for (int i = 0; i < rings.length; i++) {

                int mask = (rings[i].isMasked()) ? 1 : 0;
                maskLine += (mask + "\t");
                anglesLine += rings[i].getViewAngle() + "\t";
                avgTransLine += avgTransByRing[i] + "\t";
                acfsLine += acfsByRing[i] + "\t";
                cntcLine += contactNumberByRing[i] + "\t";
                stddevLine += stdevByRing[i] + "\t";
                distsLine += rings[i].getDist() + "\t";
                gapsLine += gapsByRing[i] + "\t";
            }

            String statistics = "MASK" + "\t" + maskLine + "\n"
                    + "ANGLES" + "\t" + anglesLine + "\n"
                    + "AVGTRANS" + "\t" + avgTransLine + "\n"
                    + "ACFS" + "\t" + acfsLine + "\n"
                    + "CNTCT#" + "\t" + cntcLine + "\n"
                    + "STDDEV" + "\t" + stddevLine + "\n"
                    + "DISTS" + "\t" + distsLine + "\n"
                    + "GAPS" + "\t" + gapsLine + "\n";

            writer.write(statistics);

            //write sensor information
            writer.write("### Contributing Sensors\n");
            writer.write("Sensor\tW1\tPCH2516\t3978\t1244\t1000\t1004\t1289\n"); //fake values

            //write observations
            writer.write("### Data\n");

        } catch (IOException ex) {
            logger.error("Cannot write LAI2200 output file", ex);
        }
    }

}
