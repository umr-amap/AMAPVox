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
package org.amapvox.commons.raster.multiband;

/**
 *
 * @author calcul
 */
public class BCommon {

    public enum NumberOfBits {

        N_BITS_1((short) 1),
        N_BITS_4((short) 4),
        N_BITS_8((short) 8),
        N_BITS_16((short) 16),
        N_BITS_32((short) 32);

        private final short nBits;

        private NumberOfBits(short nBits) {
            this.nBits = nBits;
        }
        
        public short getNumberOfBits(){
            return nBits;
        }
    }

    public enum ByteOrder {

        LITTLE_ENDIAN("I"),
        BIG_ENDIAN("M");

        private final String byteOrder;

        private ByteOrder(String byteOrder) {
            this.byteOrder = byteOrder;
        }
        
        @Override
        public String toString(){
            return byteOrder;
        }
        
    }

    public enum PixelType {

        UNSIGNED_INT(""),
        SIGNED_INT("SIGNEDINT");

        private final String pixelType;

        private PixelType(String pixelType) {
            this.pixelType = pixelType;
        }
        
        @Override
        public String toString(){
            return pixelType;
        }
    }

    public enum Layout {

        BIL("bil"),
        BIP("bip"),
        BSQ("bsq");

        private final String layout;

        private Layout(String layout) {
            this.layout = layout;
        }
        
        @Override
        public String toString(){
            return layout;
        }
    }
    
    public static boolean[] getBooleanBitsArray(int input, int numberOfBits){
        
        boolean[] bits = new boolean[numberOfBits];
        
        for (int i = bits.length-1; i >= 0; i--) {
            bits[i] = (input & (1 << i)) != 0;
        }
        
        return bits;
    }
    
    public static byte encodebool(boolean[] array) {

        byte val = 0;
        
        int count = 0;
        
        for (boolean b : array) {
            
            if (b) {
                val |= (byte)(1 << count);
            }
            
            count++;
        }
        return val;
    }
}
