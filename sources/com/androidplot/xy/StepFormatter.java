package com.androidplot.xy;

import com.androidplot.ui.SeriesRenderer;
public class StepFormatter extends LineAndPointFormatter {
    public StepFormatter() {
    }

    public StepFormatter(Integer num, Integer num2) {
        initLinePaint(num);
        initFillPaint(num2);
    }

    @Override
    public Class<? extends SeriesRenderer> getRendererClass() {
        return StepRenderer.class;
    }

    @Override
    public SeriesRenderer doGetRendererInstance(XYPlot xYPlot) {
        return new StepRenderer(xYPlot);
    }
}
