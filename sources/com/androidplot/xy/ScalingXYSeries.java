package com.androidplot.xy;
public class ScalingXYSeries implements XYSeries {
    private Mode mode;
    private double scale;
    private XYSeries series;

    public enum Mode {
        X_ONLY,
        Y_ONLY,
        X_AND_Y
    }

    public ScalingXYSeries(XYSeries xYSeries, double d, Mode mode) {
        this.series = xYSeries;
        this.scale = d;
        this.mode = mode;
    }

    @Override
    public String getTitle() {
        return this.series.getTitle();
    }

    @Override
    public int size() {
        return this.series.size();
    }

    @Override
    public Number getX(int i) {
        Number x = this.series.getX(i);
        if (this.mode == Mode.X_ONLY || this.mode == Mode.X_AND_Y) {
            if (x == null) {
                return null;
            }
            return Double.valueOf(x.doubleValue() * this.scale);
        }
        return x;
    }

    @Override
    public Number getY(int i) {
        Number y = this.series.getY(i);
        if (this.mode == Mode.Y_ONLY || this.mode == Mode.X_AND_Y) {
            if (y == null) {
                return null;
            }
            return Double.valueOf(y.doubleValue() * this.scale);
        }
        return y;
    }

    public double getScale() {
        return this.scale;
    }

    public void setScale(double d) {
        this.scale = d;
    }
}
