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
package fr.umramap.lidar.riegl;

import java.io.File;
import java.util.Iterator;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Julien Heurtebize
 */
public class RxpExtractionTest {
    
    private final static File RXP_FILE = new File(RxpExtractionTest.class.getResource("/rxp/750209_181255.mon.rxp").getFile());
    
    public RxpExtractionTest() {
    }

    /**
     * Test of openRxpFile method, of class RxpExtraction.
     */
//    @Test
//    public void testOpenRxpFile() throws Exception {
//        System.out.println("openRxpFile");
      
//
//        RxpExtraction instance = new RxpExtraction();
//        int expResult = 0;
//        int result = instance.openRxpFile(RXP_FILE);
//        assertEquals(expResult, result);
//        
//        instance.close();
//    }

    /**
     * Test of close method, of class RxpExtraction.
     */
//    @Test
//    public void testClose() {
//        System.out.println("close");
//        RxpExtraction instance = new RxpExtraction();
//        instance.close();
//        // TODO review the generated test code and remove the default call to fail.
//        fail("The test case is a prototype.");
//    }

    /**
     * Test of iterator method, of class RxpExtraction.
     */
//    @Test
//    public void testIterator() throws Exception  {
//        System.out.println("iterator");
//        RxpExtraction instance = new RxpExtraction();
//        instance.openRxpFile(RXP_FILE);
//        
//        Iterator<Shot> iterator = instance.iterator();
//        
//        while(iterator.hasNext()){
//            Shot next = iterator.next();
//            assertNotNull(next);
//        }
//        
//        instance.close();
//    }
    
}
