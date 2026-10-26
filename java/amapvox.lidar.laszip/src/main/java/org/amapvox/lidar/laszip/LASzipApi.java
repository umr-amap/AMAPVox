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

import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.ptr.ByteByReference;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.ptr.PointerByReference;
import com.sun.jna.ptr.ShortByReference;

/**
 *
 * @author pverley
 */
public class LASzipApi {
    
    public static native int jlas_copy_point(Pointer point_in, LASPoint point_out);
    
    public static native int laszip_load_dll();
    
    public static native int laszip_load_dll_from_path(String full_path);
    
    public static native int laszip_unload_dll();
    
    public static native int laszip_get_version(ByteByReference major,
            ByteByReference minor,
            ShortByReference revision,
            IntByReference build);
    
    public static native int laszip_create(PointerByReference pointer);
    
    public static native int laszip_destroy(Pointer pointer);
    
    public static native int laszip_open_reader(Pointer pointer, String uri, IntByReference is_compressed);
    
    public static native int laszip_close_reader(Pointer pointer);
    
    public static native int laszip_clean(PointerByReference pointer);
    
    public static native int laszip_get_header_pointer(Pointer pointer, PointerByReference header);
    
    public static native int laszip_get_point_pointer(Pointer pointer, PointerByReference point);
    
    public static native int laszip_read_point(Pointer pointer);
    
    static {
        Native.register("JLasApi64");
    }
    
}
