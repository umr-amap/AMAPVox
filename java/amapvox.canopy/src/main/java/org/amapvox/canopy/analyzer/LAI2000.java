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
public class LAI2000 extends CanopyAnalyzerSensor {

    public LAI2000(boolean[] masked) {

        super(
                new Ring(13, 0, 7, masked[0], 0.034f, 0.033f),
                new Ring(28, 16, 23, masked[1], 0.104f, 0.097f),
                new Ring(43, 32, 38, masked[2], 0.160f, 0.127f),
                new Ring(58, 47, 53, masked[3], 0.218f, 0.141f),
                new Ring(74, 61, 68, masked[4], 0.494f, 0.102f));

    }

    @Override
    public void writeOutput(File outputFile) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {

            /**
             * ***write header****
             */
            writer.write("FILE\tDATE\tTIME\tCROP\tPLOT\tLAI\tSEL\tDIFN\tMTA\tSEM\tSMP\n");

            DateFormat dateFormat = new SimpleDateFormat("dd M\tHH:mm:ss");
            String file = "19";
            String dateAndTime = dateFormat.format(Calendar.getInstance().getTime());
            String crop = "WHEAT";
            String plot = "5";
            float sel = Float.NaN;
            float difn = Float.NaN;
            float mta = Float.NaN;
            float sem = Float.NaN;
            float smp = Float.NaN;

            writer.write(file + "\t" + dateAndTime + "\t" + crop + "\t" + plot + "\t" + LAI + "\t" + sel + "\t" + difn + "\t" + mta + "\t" + sem + "\t" + smp + "\n");

            /**
             * ***write statistics****
             */
            String anglesLine = "",
                    cntcLine = "",
                    stddevLine = "",
                    distsLine = "",
                    gapsLine = "";

            for (int i = 0; i < rings.length; i++) {

                anglesLine += rings[i].getViewAngle() + "\t";
                cntcLine += contactNumberByRing[i] + "\t";
                stddevLine += stdevByRing[i] + "\t";
                distsLine += rings[i].getDist() + "\t";
                gapsLine += gapsByRing[i] + "\t";
            }

            String statistics = "ANGLES" + "\t" + anglesLine + "\n"
                    + "CNTCT#" + "\t" + cntcLine + "\n"
                    + "STDDEV" + "\t" + stddevLine + "\n"
                    + "DISTS" + "\t" + distsLine + "\n"
                    + "GAPS" + "\t" + gapsLine + "\n";

            writer.write(statistics);

            //write observations
        } catch (IOException ex) {
            logger.error("Cannot write LAI2000 output file", ex);
        }
    }

}
