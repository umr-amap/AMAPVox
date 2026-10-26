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
package org.amapvox.commons.util.io.file;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class FileManager {

    public static void skipLines(BufferedReader reader, int number) throws IOException {
        try {
            for (int i = 0; i < number; i++) {
                reader.readLine();
            }
        } catch (IOException ex) {
            throw ex;
        }
    }

    public static int getLineNumber(InputStreamReader stream) throws IOException {

        int count = 0;

        try {

            BufferedReader reader = new BufferedReader(stream);

            while ((reader.readLine()) != null) {
                count++;
            }

            //reader.close();
            return count;

        } catch (IOException ex) {
            throw new IOException("Cannot read file", ex);
        }
    }

    public static int getLineNumber(File file) throws IOException {

        return getLineNumber(file.getAbsolutePath());
    }

    public static int getLineNumber(String path) throws IOException {

        int count = 0;
        InputStream is;
        try {
            is = new BufferedInputStream(new FileInputStream(path));

            byte[] c = new byte[1024];

            int readChars = 0;
            boolean empty = true;
            while ((readChars = is.read(c)) != -1) {
                empty = false;
                for (int i = 0; i < readChars; ++i) {
                    if (c[i] == '\n') {
                        ++count;
                    }
                }
            }

            return count;

        } catch (FileNotFoundException ex) {
            throw ex;
        } catch (IOException ex) {
            throw ex;
        }
    }

    public static String readHeader(String path) {

        try {

            BufferedReader reader = new BufferedReader(new FileReader(new File(path)));
            String line = reader.readLine();
            reader.close();

            return line;

        } catch (FileNotFoundException ex) {
            return null;
        } catch (IOException ex) {
            return null;
        }
    }

    public static String readSpecificLine(String path, int lineNumber) throws IOException {

        try {

            BufferedReader reader = new BufferedReader(new FileReader(new File(path)));
            int count = 0;
            String line = null;

            do {

                line = reader.readLine();
                count++;
            } while (count != lineNumber);

            return line;

        } catch (FileNotFoundException ex) {
            throw ex;
        } catch (IOException ex) {
            throw ex;
        }
    }

    public static String getExtension(File file) {

        int dotIndex = file.getName().lastIndexOf(".");

        if (dotIndex == -1) {
            return "";
        } else {
            String extension = file.getName().substring(dotIndex, file.getName().length());

            return extension;
        }
    }

    /**
     * From https://www.baeldung.com/java-filename-without-extension
     *
     * @param filename
     * @param removeAllExtensions
     * @return
     */
    public static String removeFileExtension(String filename, boolean removeAllExtensions) {
        if (filename == null || filename.isEmpty()) {
            return filename;
        }

        String extPattern = "(?<!^)[.]" + (removeAllExtensions ? ".*" : "[^.]*$");
        return filename.replaceAll(extPattern, "");
    }

    public static String removeFileExtension(String filename) {
        return removeFileExtension(filename, false);
    }
}
