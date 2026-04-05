package utils;

import gui.Gui;
import gui.Math;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.geom.GeneralPath;
import java.util.TreeMap;

import static gui.DrawGraphics.dx;
import static gui.DrawGraphics.dy;


public class Test {

    public static int zoom = 0, lastSavedZoom = 0;
    public static int x, y, dx, dy;
    public static TreeMap<Integer, Double> list = new TreeMap<>();

    public static void main(String[] args) {
        JFrame jf = new JFrame();
        jf.setSize(500,500);
        jf.setUndecorated(true);

        JPanel jp = new DrawingPanel();

        jf.add(jp);
        jf.addMouseWheelListener(e -> {
            if (e.getWheelRotation() == 1) zoom--;
            else zoom ++;
            jp.repaint();
        });
        jf.addMouseMotionListener(new MouseMotionListener() {
            @Override
            public void mouseDragged(MouseEvent e) {
                dx += e.getX() - x;
                dy += e.getY() - y;
                x = e.getX();
                y = e.getY();
                jp.repaint();
            }
            @Override public void mouseMoved(MouseEvent e) {}
        });
        jf.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {

            }

            @Override
            public void mousePressed(MouseEvent e) {
                x = e.getX();
                y = e.getY();
            }

            @Override
            public void mouseReleased(MouseEvent e) {

            }

            @Override
            public void mouseEntered(MouseEvent e) {

            }

            @Override
            public void mouseExited(MouseEvent e) {

            }
        });

        jf.requestFocus();
        jf.setVisible(true);
    }

    public static class DrawingPanel extends JPanel {

        @Override
        protected void paintComponent(Graphics g1) {
            super.paintComponent(g1);
            Graphics2D g = Gui.getG2D(g1);

            Rectangle box = new Rectangle(20,20,460,460);

            g.translate(box.x, box.y);
            g.drawRect(dx,dy,40,40);
            g.drawRect(0,0,460,460);

            //x and y axis
            g.drawLine(0,box.height/2, box.width, box.height/2);
            g.drawLine(box.width/2,0, box.width/2, box.height);

            String function = "tan(x^2)";

            GeneralPath path = new GeneralPath();
            if (lastSavedZoom != zoom) list.clear();
            for (int i = -box.width/2 - dx; i < box.width/2 - dx; i++) {
                if (list.containsKey(i)) continue;
                String fx = Math.exprEvaluator.eval("(" + i + ")/(50*2^(" + zoom + "/4))") + "";
                String fy = Math.exprEvaluator.eval(function.replace("x", "(" + fx + ")")) + "";
                double y = Math.exprEvaluator.eval("(" + fy + ")*50*2^(" + zoom + "/4)").toDoubleDefault();
                list.put(i, y);
            }

            //Draw
            boolean b = true;
            for (int i : list.keySet()) {
                double y = list.get(i);
                if (b) {
                    b = false;
                    path.moveTo(i + (float) box.width / 2 + dx, -y + (float) box.height / 2 + dy);
                } else {
                    path.lineTo(i + (float) box.width / 2 + dx, -y + (float) box.height / 2 + dy);
                }
            }

            g.setColor(new Color(60, 175, 28));
            g.draw(path);
            lastSavedZoom = zoom;
        }

    }

}
