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
package org.amapvox.lidar.commons;

import org.amapvox.commons.util.filter.FloatFilter;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import javax.vecmath.Matrix4d;

/**
 *
 * @author Julien Heurtebize (julienhtbe@gmail.com)
 */
public class LidarScan {

    private final File file;
    private final Matrix4d matrix;
    private final List<FloatFilter> filters;
    private final String name;

    public LidarScan(File file, Matrix4d matrix, String name) {
        this.file = file;
        this.matrix = matrix;
        this.name = name;
        filters = new ArrayList();
    }
    
    public LidarScan(File file, Matrix4d matrix) {
        this(file, matrix, file.getName());
    }

    @Override
    public String toString() {
        return name + " (" + file.getAbsolutePath() + ")";
    }
    
    public void addFilter(FloatFilter filter) {
        filters.add(filter);
    }
     
    public File getFile() {
        return file;
    }

    public String getName() {
        return name;
    }

    public Matrix4d getMatrix() {
        return matrix;
    }
}
