package enums;

import gui.Gui;
import utils.Class;

import java.awt.*;
import java.awt.geom.GeneralPath;
import java.util.ArrayList;
import java.util.Collections;


import static gui.DrawGraphics.dx;
import static gui.DrawGraphics.dy;

public class Graph extends Class {

    public enum FunctionType {
        FUNCTION, DERIVATIVE, SECOND_DERIVATIVE, INTEGRAL
    }

    public ArrayList<GraphPoint> gp;
    public final Color color;
    private boolean isDrawable, visible, finished;
    public String function;
    public FunctionType functionType;
    public String originalFunction;
    public int oldZoom;

    public Graph(String function, FunctionType functionType, Color color, Rectangle bounds, int zoom) {
        this.originalFunction = "";
        this.color = color;
        this.isDrawable = false;
        this.visible = false;
        this.finished = false;
        this.gp = new ArrayList<>();
        this.functionType = functionType;
        this.setFunction(function, bounds, zoom);
        this.loadPointsForFirstTime(bounds, zoom);
    }

    public void loadPointsForFirstTime (Rectangle bounds, int zoom) {
        gp = getAllPoints(20 - dx, Gui.width - 20 - dx, zoom);
        oldZoom = zoom;
    }

    public void updateAllPoints (Rectangle bounds, int zoom) {

        // clear all points that are not in bounds and add all points that are new
        int a1 = gp.get(0).getIntX();
        int a2 = bounds.x - dx;
        int b1 = gp.get(gp.size()-1).getIntX();
        int b2 = bounds.x + bounds.width - dx;

        ArrayList<GraphPoint> remove = new ArrayList<>();
        if (a1 < a2) {
            for (GraphPoint g : gp) {
                if (g.getX() < a2) remove.add(g);
                else break;
            }
            gp.addAll(gp.size(), getAllPoints(b1, b2, zoom));
        } else if (a1 > a2) {
            ArrayList<GraphPoint> temp = new ArrayList<>(gp); Collections.reverse(temp);
            for (GraphPoint g : temp) {
                if (g.getX() > b2) remove.add(g);
                else break;
            }
            gp.addAll(0, getAllPoints(a2, a1, zoom));
        }
        gp.removeAll(remove);

    }

    private ArrayList<GraphPoint> getAllPoints (int start, int end, int zoom) {
        ArrayList<GraphPoint> list = new ArrayList<>();
        try {
            String x, y;
            for (int i = start; i <= end + 1; i++) {

                x = "" + exprEvaluator.eval("(" + i + "-" + Gui.width + "/2)/" + zoom);
                try {
                    y = "" + exprEvaluator.eval(function.replace("x", "(" + x + ")"));
                    GraphPoint g = new GraphPoint(x, y, zoom, true);
                    list.add(g);
                } catch (Exception e) {
                    list.add(new GraphPoint(x, "0", zoom, false));
                }

            }
        } catch (Exception ignored) {}
        return list;
    }

    public void update(Rectangle bounds, int zoom) {
        if (oldZoom == zoom) {
            updateAllPoints(bounds, zoom);
        } else loadPointsForFirstTime(bounds, zoom);
        isDrawable = true;
        this.finished = true;
        Gui.draw.repaint();
        oldZoom = zoom;
    }

    public void draw (Graphics2D g) {
        if (!isDrawable) return;
        g.setColor(color);
        g.setStroke(new BasicStroke(2));

        GeneralPath path = new GeneralPath();
        ArrayList<GraphPoint> clone = new ArrayList<>(this.gp);
        path.moveTo(clone.get(0).getX() + dx, clone.get(0).getY() + dy);

        for (int i = 1; i < clone.size() - 1; i++) {
            if (!clone.get(i).exists()) {
                path.moveTo(clone.get(i+1).getX() + dx, clone.get(i+1).getY() + dy);
                continue;
            }
            if (clone.get(i).getY() > 0 && clone.get(i-1).getY() < 0 || clone.get(i).getY() < 0 && clone.get(i-1).getY() > 0) {
                path.moveTo(clone.get(i).getX() + dx, clone.get(i).getY() + dy);
            } else
            path.lineTo(clone.get(i).getX() + dx, clone.get(i).getY() + dy);
        }
        g.draw(path);
    }

    public Color getColor() {
        return color;
    }

    public void setVisible (boolean visible) {
        this.visible = visible;
    }

    public boolean finished() {
        return this.finished;
    }

    public void changeVisibility() {
        this.visible = !this.visible;
    }

    public boolean isVisible() {
        return this.visible;
    }

    public boolean isDrawable() {
        return this.isDrawable;
    }

    public void setFunction (String function, Rectangle bounds, int zoom) {
        if (this.originalFunction.equals(function)) return;
        switch (functionType) {
            case FUNCTION -> this.function = function;
            case DERIVATIVE -> this.function = exprEvaluator.eval("D(" + function + ",x)").fullFormString();
            case SECOND_DERIVATIVE -> this.function = exprEvaluator.eval("D(D(" + function + ",x),x)").fullFormString();
            case INTEGRAL -> this.function = exprEvaluator.eval("Integrate(" + function + ",x)").fullFormString();
        }
        this.originalFunction = function;
        loadPointsForFirstTime(bounds, zoom);
    }

    public void setDrawable (boolean drawable) {
        this.isDrawable = drawable;
    }

}
