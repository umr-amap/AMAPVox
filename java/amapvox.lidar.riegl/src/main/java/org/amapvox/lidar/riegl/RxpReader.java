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
package org.amapvox.lidar.riegl;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Iterator;
import java.util.logging.Level;
import java.util.logging.Logger;
import me.tongfei.progressbar.ProgressBar;
import me.tongfei.progressbar.ProgressBarBuilder;
import me.tongfei.progressbar.ProgressBarStyle;

/**
 *
 * @author pverley
 */
public class RxpReader {

    public static void main(String[] args) {

        try {

            if (null == args || args.length < 1) {
                throw new NullPointerException("No RXP file provided...");
            }

            File file = new File(args[0]);
            if (!file.exists()) {
                throw new FileNotFoundException("RXP file " + file.toString() + " does not exist");
            }

            try (RxpExtraction extraction = new RxpExtraction()) {
                extraction.open(file);
                Iterator<RxpShot> iterator = extraction.iterator();
                ProgressBarBuilder pbb = new ProgressBarBuilder()
                        .setInitialMax(file.length())
                        .setTaskName(file.getName())
                        .setUnit("MiB", 1048576)
                        .setStyle(ProgressBarStyle.ASCII);
                RxpShot shot;
                int nshot = 0;
                Logger.getLogger(RxpExtraction.class.getName()).log(Level.INFO, "Reading RXP file {0}", file.getName());
                try (ProgressBar pb = pbb.build()) {
                    while (iterator.hasNext()) {
                        shot = iterator.next();
                        nshot++;
                        pb.stepTo(extraction.progress());
                    }
                }
                Logger.getLogger(RxpExtraction.class.getName()).log(Level.INFO, "Scanned {0} shots successfully", nshot);
            }

        } catch (Exception ex) {
            Logger.getLogger(RxpExtraction.class.getName()).log(Level.SEVERE, "Failed to read RXP file", ex);
        }
    }

}
