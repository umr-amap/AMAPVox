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
package org.amapvox.lidar.laszip;

import com.sun.jna.Platform;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

/**
 *
 * @author pverley
 */
public class LASzipLoader {
    
    public static String getLibrary() throws IOException {

        String osArch = System.getProperty("os.arch");
        String osName = System.getProperty("os.name").toLowerCase();
        
        // 64-Bit only
        if (!Platform.is64Bit()) {
            throw new UnsupportedOperationException("LASzip library has only been compiled for 64-Bit architectures.");
        }

        // library path
        String libPath;
        if (Platform.isWindows()) {
            libPath = "LASzip64.dll";
        } else if (Platform.isLinux()) {
            libPath = "liblaszip64.so";
        } else {
            throw new UnsupportedOperationException("LASzip library, platform " + osName + ":" + osArch + " not supported.");
        }

        // input stream
        InputStream is = LASzipLoader.class.getResource(libPath).openStream();
        if (null == is) {
            throw new NullPointerException("LASzip library not found " + libPath);
        }

        // copy library to temporary file
        Path file = Files.createTempFile("laszip-", ".tmp");
        Files.copy(is, file, StandardCopyOption.REPLACE_EXISTING);

        // delete tmp file
        file.toFile().deleteOnExit();
        
        return file.toString();
    }
    
}
