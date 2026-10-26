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
package org.amapvox.viewer3d.loading.texture;

import java.awt.AlphaComposite;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;

/**
 *
 * @author Julien Heurtebize
 */
public class StringToImage {
    
    private Font font;
    private Font defaultFont;
    private Color backgroundColor;
    private Color textColor;
    private Graphics2D graphics;
    private BufferedImage image;
    private int width;
    private int height;
    private boolean adaptableFontSize;
    private Canvas canvas;
    private String text;
    private int xCoordinate;
    

    public static int getMaxFittingFontSize(Graphics g, Font font, String string, int nbLines, int width, int height) {
        
        int minSize = 0;
        int maxSize = 288;
        int curSize = font.getSize();

        while (maxSize - minSize > 2) {
            FontMetrics fm = g.getFontMetrics(new Font(font.getName(), font.getStyle(), curSize));
            int fontWidth = fm.stringWidth(string);
            int fontHeight = fm.getLeading() + fm.getMaxAscent() + fm.getMaxDescent();

            if ((fontWidth > width) || ((fontHeight*nbLines) > height)) {
                maxSize = curSize;
                curSize = (maxSize + minSize) / 2;
            } else {
                minSize = curSize;
                curSize = (minSize + maxSize) / 2;
            }
        }

        return curSize;
    }
    
    public StringToImage(int width, int height) {
        
        this.textColor = new Color(0, 0, 0, 255);
        this.backgroundColor = new Color(0, 0, 0, 0);
        this.width = width;
        this.height = height;
        
        
        image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        graphics = (Graphics2D)image.createGraphics();

        setFont(new Font("Courier", Font.BOLD, 40));

        canvas = new Canvas();
    }
    
    public BufferedImage buildImage(){
        
        //fill with opaque color
        graphics.setPaint(new Color(255, 255, 255, 255));
        graphics.fillRect(0, 0, width, height);

        //fill with transparency (or not)
        graphics.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC));
        graphics.setPaint(backgroundColor);
        graphics.fillRect(0, 0, width, height);
        
        //draw strings
        FontMetrics fontMetrics = canvas.getFontMetrics(font);
        Rectangle2D stringBounds = fontMetrics.getStringBounds("Hello world", graphics);
        
        int textHeight = (int) stringBounds.getHeight();
        int startY = textHeight;
        
        String[] lines = text.split("\n");
        
        graphics.setPaint(textColor);
        
        for(String line : lines){
            graphics.drawString(line, xCoordinate, startY);
            startY += textHeight;
        }
        
        return image;
    }
    
    public void setFont(Font font){
        this.font = font;
        defaultFont = new Font(font.getName(), font.getStyle(), font.getSize());
    }
    
    public void setBackgroundColor(Color color){
        this.backgroundColor = color;
    }
    
    public void setTextColor(Color textColor){
        this.textColor = textColor;
    }
    
    public void setText(String text, int xCoordinate, int yCoordinate){
        
        this.text = text;
        this.xCoordinate = xCoordinate;
        
        graphics.setBackground(backgroundColor);
        
        String[] lines = text.split("\n");
        
        String largestLine = "";
        
        for(String line : lines){
            if(line.length() > largestLine.length()){
                largestLine = line;
            }
        }
        
        if(adaptableFontSize){
            
            int maxFittingFontSize = getMaxFittingFontSize(graphics, defaultFont, largestLine, lines.length, width, height);

            font = new Font(font.getName(), font.getStyle(), maxFittingFontSize);
            
        }
        
        
        
        graphics.setFont(font);
    }

    /**
     * Is the font size re-computed to fit the size of the texture.
     * @return 
     */
    public boolean isAdaptableFontSize() {
        return adaptableFontSize;
    }

    /**
     * Re-compute the font size to fit the size of the texture.
     * @param adaptableFontSize 
     */
    public void setAdaptableFontSize(boolean adaptableFontSize) {
        this.adaptableFontSize = adaptableFontSize;
    }
    
}
