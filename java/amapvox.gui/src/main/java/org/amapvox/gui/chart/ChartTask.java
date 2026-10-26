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
package org.amapvox.gui.chart;

import java.io.File;
import javafx.application.Platform;
import javafx.geometry.Rectangle2D;
import javafx.stage.Screen;
import org.amapvox.commons.AVoxTask;
import org.amapvox.commons.Configuration;
import org.amapvox.commons.javafx.chart.ChartViewer;
import org.jfree.chart.JFreeChart;

/**
 *
 * @author pverley
 */
public class ChartTask extends AVoxTask {

    public ChartTask(File file, int ncpu) {
        super(file, ncpu);
    }

    @Override
    protected Class<? extends Configuration> getConfigurationClass() {
        return ChartConfiguration.class;
    }

    @Override
    protected void doInit() throws Exception {
    }

    @Override
    public String getName() {
        return "Verticale profile chart";
    }

    @Override
    public File[] call() throws Exception {

        ChartConfiguration cfg = (ChartConfiguration) getConfiguration();

        Platform.runLater(() -> {

            int maxChartNumberInARow = Math.max(1, cfg.getMaxChartNumberInARow());

            ChartViewer chartViewer = new ChartViewer("Charts", 270, 600, maxChartNumberInARow);

            cfg.getListVoxelFileChart().forEach(voxelFileChart -> voxelFileChart.loaded = true);

            VoxelFileChart[] voxelFileChartArray = new VoxelFileChart[cfg.getListVoxelFileChart().size()];
            cfg.getListVoxelFileChart().toArray(voxelFileChartArray);

            VoxelsToChart voxelsToChart = new VoxelsToChart(voxelFileChartArray);

            if (cfg.isSplit()) {
                voxelsToChart.configureQuadrats(cfg.getSplitAxis(), cfg.getSplitCount(), cfg.getSplitLength());
            } else {
                voxelsToChart.configureQuadrats(VoxelsToChart.QuadratAxis.Y_AXIS, 1, -1);
            }

            // chart from variable profile
            JFreeChart[] charts = voxelsToChart.getAttributProfileCharts(
                    cfg.getVariableName(), cfg.getLayerReference());

            if (charts != null) {
                int chartWidth = 200;

                int nChartRow = Math.min(charts.length, maxChartNumberInARow);
                int stageWidth = nChartRow * chartWidth;
                Rectangle2D primaryScreenBounds = Screen.getPrimary().getVisualBounds();
                double screenWidth = primaryScreenBounds.getWidth();
                if (stageWidth > screenWidth) {
                    chartViewer.getStage().setWidth(screenWidth);
                } else {
                    chartViewer.getStage().setWidth(stageWidth);
                }

                for (JFreeChart chart : charts) {
                    chartViewer.insertChart(chart);
                }
                chartViewer.show();

            }
        });
        return null;
    }

}
