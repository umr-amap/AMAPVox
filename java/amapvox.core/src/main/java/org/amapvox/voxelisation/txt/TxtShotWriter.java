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
package org.amapvox.voxelisation.txt;

import org.amapvox.commons.util.IteratorWithException;
import org.amapvox.shot.Shot;
import org.amapvox.voxelisation.las.LasShotExtractor;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;

/**
 *
 * @author pverley
 */
public class TxtShotWriter {
    
    private final LasShotExtractor lasShotExtractor;
    
    public TxtShotWriter(LasShotExtractor lasShotExtractor) {
        this.lasShotExtractor = lasShotExtractor;
    }
    
    public void write(File file) throws Exception {
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {

            writer.write("xOrigin yOrigin zOrigin xDirection yDirection zDirection nbEchoes r1 r2 r3 r4 r5 r6 r7 c1 c2 c3 c4 c5 c6 c7\n");

            IteratorWithException<Shot> iterator = lasShotExtractor.iterator();

            Shot shot;

            while ((shot = (Shot) iterator.next()) != null) {

                String line = shot.origin.x + " " + shot.origin.y + " " + shot.origin.z + " " + shot.direction.x + " " + shot.direction.y + " " + shot.direction.z + " " + shot.getEchoesNumber();

                for (int i = 0; i < shot.getEchoesNumber(); i++) {
                    line += " " + shot.getRange(i);
                }

                for (int i = shot.getEchoesNumber(); i < 7; i++) {
                    line += " " + "NaN";
                }

                for (int i = 0; i < shot.getEchoesNumber(); i++) {
                    line += " " + shot.getEcho(i).getInteger("classification");
                }

                for (int i = shot.getEchoesNumber(); i < 7; i++) {
                    line += " " + "NaN";
                }

                line += "\n";

                writer.write(line);
            }
        }
    }
    
}
