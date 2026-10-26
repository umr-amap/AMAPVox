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
package org.amapvox.canopy.lightmap;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import org.amapvox.canopy.util.Time;

/**
 *
 * @author Julien Heurtebize, Philippe Verley
 */
public class SimulationPeriod {

    final private static SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd HH:mm");

    private final float clearnessCoefficient;
    private final Calendar startDate;
    private final Calendar endDate;

    public SimulationPeriod(Calendar startDate, Calendar endDate, float clearnessCoefficient) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.clearnessCoefficient = clearnessCoefficient;
    }

    public static SimulationPeriod parse(String startDateAsString, String endDateAsString, String clearnessCoefficientAsString) throws IOException {
        return new SimulationPeriod(
                toCalendar(startDateAsString),
                toCalendar(endDateAsString),
                Float.parseFloat(clearnessCoefficientAsString));
    }

    private static Calendar toCalendar(String dateAsString) throws IOException {
        Calendar calendar = Calendar.getInstance();
        try {
            calendar.setTime(DATE_FORMAT.parse(dateAsString));
            return calendar;
        } catch (ParseException ex) {
            StringBuilder sb = new StringBuilder();
            sb.append("Failed to parse date ")
                    .append(dateAsString)
                    .append(" from simulation period. ");
            sb.append("Should be ").append(DATE_FORMAT.getDateFormatSymbols().toString());
            throw new IOException(sb.toString(), ex);
        }
    }

    public float getClearnessCoefficient() {
        return clearnessCoefficient;
    }

    public String startDateToString() {
        return DATE_FORMAT.format(startDate.getTime());
    }

    public Time startDateToTime() {
        return toTime(startDate);
    }

    public String endDateToString() {
        return DATE_FORMAT.format(endDate.getTime());
    }

    public Time endDateToTime() {
        return toTime(endDate);
    }

    @Override
    public String toString() {
        return startDateToString() + " => " + endDateToString();
    }
    
    private Time toTime(Calendar calendar) {
        return new Time(
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.DAY_OF_YEAR),
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE));
    }

}
