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

import org.amapvox.commons.raster.asc.AsciiGridHelper;
import org.amapvox.commons.raster.asc.Raster;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import javax.vecmath.Matrix4d;
import org.amapvox.commons.math.util.MatrixUtility;

/**
 *
 * @author pverley
 */
public class DigitalTerrainModelManager {

    private final File file;
    private final Matrix4d vopMatrix;

    private Raster dtm;

    public DigitalTerrainModelManager(File file, Matrix4d vopMatrix) {

        this.file = file;
        this.vopMatrix = (null != vopMatrix)
                ? vopMatrix
                : MatrixUtility.identity4d();
    }

    public void init() throws IOException {

        if (null == file || !file.exists()) {
            throw new FileNotFoundException("DTM file not found, " + file);
        }

        try {
            dtm = AsciiGridHelper.readFromAscFile(file);
            dtm.setTransformationMatrix(vopMatrix);
        } catch (Exception ex) {
            StringBuilder sb = new StringBuilder();
            sb.append("Failed to load DTM file ");
            sb.append(file.getAbsoluteFile());
            sb.append('\n');
            sb.append("It must be an ASCII file (*.asc)");
            throw new IOException(sb.toString(), ex);
        }
    }
    
    public String getFile() {
        return file.getAbsolutePath();
    }

    public Raster getDTM() {
        return dtm;
    }
}
