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
package org.amapvox.voxelisation.output;

import org.amapvox.commons.Voxel;
import org.amapvox.commons.AVoxTask;
import org.amapvox.voxelfile.VoxelFileHeader;
import org.amapvox.voxelisation.VoxelSpace;
import org.amapvox.voxelisation.VoxelizationCfg;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;

/**
 *
 * @author pverley
 */
public class TxtVoxelFileOutput extends AbstractOutput {

    private final boolean skipEmptyVoxel;

    public TxtVoxelFileOutput(AVoxTask task, VoxelizationCfg cfg, VoxelSpace vxsp, boolean enabled) {
        super(task, cfg, vxsp, enabled);
        this.skipEmptyVoxel = cfg.skipEmptyVoxel();
    }

    @Override
    public File[] write() throws IOException {

        File outputFile = cfg.getOutputFile();
        String fileName = outputFile.getName();
        LOGGER.info("Writing file " + outputFile.getAbsolutePath());

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {

            // header
            writer.write(new VoxelFileHeader(cfg).toString() + "\n");
            
            // variables
            String[] variables = Arrays.asList(OutputVariable.values()).stream()
                    .filter(v -> cfg.isOutputVariableEnabled(v))
                    .map(v -> v.getVariableName())
                    .toArray(String[]::new);
            
            // voxels
            int ivox = 0;
            int nvox = cfg.getDimension().x * cfg.getDimension().y * cfg.getDimension().z;
            for (int i = 0; i < cfg.getDimension().x; i++) {
                for (int j = 0; j < cfg.getDimension().y; j++) {
                    for (int k = 0; k < cfg.getDimension().z; k++) {
                        // task cancelled
                        if (task.isCancelled()) {
                            return null;
                        }
                        // current voxel
                        progress("Writing file " + fileName, ivox++, nvox);
                        Voxel voxel = vxsp.getVoxel(i, j, k);

                        // skip empty voxel
                        if (skipEmptyVoxel && voxel.npulse <= 0) {
                            continue;
                        }

                        // write line
                        writer.write(voxel.variablesToString(variables, cfg.getDecimalFormat()) + "\n");
                    }
                }
            }
        }
        return new File[]{outputFile};
    }

}
