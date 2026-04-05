package enums;

import gui.Gui;

import static gui.Math.exprEvaluator;

public class GraphPoint {

    private double x, y;
    private int intX, intY;
    private boolean exists;
    private final String fx, fy;

    public GraphPoint(String fx, String fy, int zoom, boolean exists) {
        this.fx = fx;
        this.fy = fy;
        this.exists = exists;
        try {
            this.x = exprEvaluator.eval("(" + fx + ")*(" + zoom + ")+(" + Gui.width + ")/2").toDoubleDefault();
            this.y = exprEvaluator.eval("150+((" + Gui.height + ")-170)/2-((" + fy + ")*(" + zoom + "))").toDoubleDefault();

            this.intX = Integer.parseInt("" + exprEvaluator.eval("Round((" + fx + ")*(" + zoom + ")+(" + Gui.width + ")/2)"));
            this.intY = Integer.parseInt("" + exprEvaluator.eval("Round(150+((" + Gui.height + ")-170)/2-((" + fy + ")*(" + zoom + ")))"));
            this.exists = true;
        } catch (Exception e) {
            this.x = 0;
            this.y = 0;
            this.exists = false;
        }
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public int getIntX() {
        return intX;
    }

    public int getIntY() {
        return intY;
    }

    public String getFX() {
        return fx;
    }

    public String getFY() {
        return fy;
    }

    public boolean exists() {
        return this.exists;
    }

}
