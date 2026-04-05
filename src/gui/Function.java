package gui;

import org.matheclipse.core.interfaces.IExpr;

import java.awt.*;
import java.awt.geom.GeneralPath;
import java.util.TreeMap;

public class Function {

    public String function;
    public TreeMap<Integer, Double> list = new TreeMap<>();
    public Color color;
    public boolean visible, funcionChanged;
    public int lastSavedZoom;

    public Function(String function, Color color) {
        this.visible = false;
        this.function = function;
        this.color = color;
    }

    private void calc (Rectangle box, int zoom, int dx) {
        if (lastSavedZoom != zoom || funcionChanged) list.clear();
        for (int i = -box.width/2 - dx; i < box.width/2 - dx; i++) {
            if (list.containsKey(i)) continue;
            try {
                String fx = Math.exprEvaluator.eval("(" + i + ")/(50*2^(" + zoom + "/4))") + "";
                IExpr expr = Math.exprEvaluator.eval(function.replace("x", "(" + fx + ")"));

                if (!expr.isRealResult()) continue;
                String fy = expr + "";

                double y = -Math.exprEvaluator.eval("(" + fy + ")*50*2^(" + zoom + "/4)").toDoubleDefault();
                list.put(i, y);
            } catch (Exception e) {
            }

        }
        lastSavedZoom = zoom;
        funcionChanged = false;
    }

    public void draw (Graphics2D g, Rectangle box, int zoom, int dx, int dy) {
        calc(box, zoom, dx);
        GeneralPath path = new GeneralPath();
        boolean b = true;

        int last = -1;
        int trend = 0; // -1 = negative, 1 = positive, 0 = none

        for (int i : list.keySet()) {
            double y = list.get(i);
            if (b) {
                b = false;
                path.moveTo(i + (float) box.width / 2 + dx, y + (float) box.height / 2 + dy);
                last = i;
                continue;
            }
            if (list.get(i) > 0 && list.get(last) < 0 && trend < 0 || list.get(i) < 0 && list.get(last) > 0 && trend > 0)
                path.moveTo(i + (float) box.width / 2 + dx, y + (float) box.height / 2 + dy);
            else
                path.lineTo(i + (float) box.width / 2 + dx, y + (float) box.height / 2 + dy);
            trend = list.get(i).compareTo(list.get(last));
            last = i;
        }

        g.setColor(color);
        g.draw(path);
    }

    public Color getColor() {
        return color;
    }

    public void setFunction(String function) {
        if (this.function.equals(function)) return;
        this.function = function;
        funcionChanged = true;
    }

    public void setVisible (boolean visible) {
        this.visible = visible;
    }

    public void changeVisibility() {
        this.visible = !this.visible;
    }

    public boolean isVisible() {
        return this.visible;
    }

}
