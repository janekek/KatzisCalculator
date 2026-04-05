package gui;

import enums.Mode;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class Draw extends JPanel {

    public Graphics2D g;
    public ArrayList<Drawable> drawables = new ArrayList<>();
    public boolean first = true;

    public Draw() {
        drawables.add(new DrawUtils());
        drawables.add(new DrawMath());
        drawables.add(new DrawGraphics());
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g1) {
        Graphics2D g = Gui.getG2D(g1);
        this.g = g;
        super.paintComponent(g);
        this.setBounds(0, 0, Gui.width, Gui.height);
        setBackground(new Color(0,21,42));

        if (first) doFirst();
        drawables.forEach(drawable -> {
            if (drawable.mode() == null || drawable.mode() == Mode.currentMode()) drawable.draw(g);
        });
    }

    public void update () {
        if (!first)
            drawables.forEach(drawable -> {
                if (drawable.mode() == Mode.currentMode()) drawable.update();
            });
    }

    public void doFirst () {
        drawables.forEach(drawable -> drawable.initializeDraw(g));
        first = false;
    }
}
