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
package org.amapvox.canopy.util;

/**
 * A time class.
 *
 * @author J. Dauzat - May 2012
 */
public class Time {

    public int year;
    public int doy; // Day of Year
    public int hour;
    public int minutes;
    public float hourDecimal;

    public Time() {
        //
    }

    public Time(int year, int doy, float hd) {
        this.year = year;
        this.doy = doy;
        this.hourDecimal = hd;
        hourMinutes(hd);
    }

    public Time(int year, int doy, int hour, int minutes) {
        this.year = year;
        this.doy = doy;
        this.hourDecimal = decimalHour(hour, minutes);
    }

    public Time(String codedString) throws Exception {
        String[] tokens = codedString.split("/");

        this.year = Integer.parseInt(tokens[0].trim());
        this.doy = Integer.parseInt(tokens[1].trim());
        this.hourDecimal = Float.parseFloat(tokens[2].trim());
        hourMinutes(this.hourDecimal);
    }

    public static float decimalHour(int hour, int minutes) {
        return hour + (minutes / 60f);
    }

    public static float decimalHour(int hour, int minutes, int secunds) {
        return hour + (minutes / 60f) + (secunds / 3600f);
    }

    private void hourMinutes(float hourDecimal) {
        hour = (int) hourDecimal;
        minutes = (int) ((hourDecimal - hour) * 60);
    }

    @Override
    public String toString() {
        return "y: " + year + "\tdoy: " + doy + "\t" + hour + "h" + minutes;
    }

    public void setMinutes(int min) {
        this.minutes = min;
        this.hourDecimal = decimalHour(this.hour, this.minutes);
    }

}
