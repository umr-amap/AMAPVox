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
package org.amapapvox.lidar.txt;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

/**
 *
 * @author Julien Heurtebize
 */
public class ShotWriter2 {

    private final ShotFileContext context;
    private final BufferedWriter writer;
    private final DecimalFormat formatter = new DecimalFormat("###.#######################");
    
    public ShotWriter2(ShotFileContext context, File file) throws IOException {
        
        DecimalFormatSymbols symbols = new DecimalFormatSymbols();
        symbols.setDecimalSeparator('.');
        
        formatter.setDecimalFormatSymbols(symbols);
        this.context = context;
        writer = new BufferedWriter(new FileWriter(file));
        
        String attributesTypesLine = "INTEGER DOUBLE DOUBLE DOUBLE DOUBLE DOUBLE DOUBLE DOUBLE DOUBLE";
        String attributesLine = "shotID shotTimeStamp xOrigin yOrigin zOrigin xDirection yDirection zDirection range";
        
        Column[] extraColumns = context.getExtraColumns();
        
        for(Column extraColumn : extraColumns){
            attributesTypesLine += " " + extraColumn.getType().toString();
            attributesLine += " " + extraColumn.getName();
        }
        
        writer.write(attributesTypesLine + "\n");
        writer.write(attributesLine + "\n");
    }
    
    public void write(Shot shot, double shotTimeStamp) throws IOException{
        
        if(shot.getNbEchoes() > 0){
            
            for (Echo echo : shot.getEchoes()) {
                
                String line = 
                        shot.getId()+" "+ shotTimeStamp + " "+
                        formatter.format(shot.getXOrigin())+" "+formatter.format(shot.getYOrigin())+" "+formatter.format(shot.getZOrigin())+" "+
                        formatter.format(shot.getXDirection())+" "+formatter.format(shot.getYDirection())+" "+formatter.format(shot.getZDirection())+" "+
                        formatter.format(echo.getRange());
                
                for(Object object : echo.getObjects()){
                    line += " "+object;
                }
                
                writer.write(line+"\n");
            }
        }else{
            writer.write(shot.getId()+" "+ shotTimeStamp + " "+
                        formatter.format(shot.getXOrigin())+" "+formatter.format(shot.getYOrigin())+" "+formatter.format(shot.getZOrigin())+" "+
                        formatter.format(shot.getXDirection())+" "+formatter.format(shot.getYDirection())+" "+formatter.format(shot.getZDirection())+"\n");
        }
        
    }
    
    public void close() throws IOException{
        writer.close();
    }
}
