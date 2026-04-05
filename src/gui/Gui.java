package gui;

import io.*;
import io.Button;
import utils.ComponentResizer;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.MouseMotionListener;

public class Gui extends JLabel {

    public static int width = 400, height = 550;
    public static JFrame jf;
    public static int frames = 0;
    public static Draw draw;

    public static void create () {

        jf = new JFrame("Katzis Calculator");

        //General settings
        jf.setLayout(null);
        jf.setUndecorated(true);
        jf.setSize(width, height);
        jf.setResizable(true);


        //Listener
        Button.ButtonListener.initialize(jf);
        jf.addKeyListener(new KeyListener());
        jf.addMouseMotionListener(new MoveWindow());
        jf.addMouseListener(new MouseListener());
        jf.addMouseMotionListener(new MouseListener());
        jf.addMouseWheelListener(new MouseListener());
        jf.addMouseListener(new MoveWindow());
        jf.addComponentListener(new ComponentAdapter()
        {
            public void componentResized(ComponentEvent e) {
                Component c = (Component)e.getSource();
                Gui.width = c.getWidth();
                Gui.height = c.getHeight();
            }
        });

        //WindowResizing
        ComponentResizer cr = new ComponentResizer();
        cr.registerComponent(jf);
        cr.setSnapSize(new Dimension(10, 10));
        cr.setMinimumSize(new Dimension(width, height));

        //Draws
        draw = new Draw();
        draw.setVisible(true);
        draw.setBounds(0, 0, width, height);
        jf.add(draw);

        //Rest
//        jf.pack();
        jf.requestFocus();
        jf.setVisible(true);

    }

    public static Graphics2D getG2D (Graphics g) {
        Graphics2D g2 = (Graphics2D)g;
        g2.setRenderingHint(RenderingHints.KEY_ALPHA_INTERPOLATION, RenderingHints.VALUE_ALPHA_INTERPOLATION_QUALITY);
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_COLOR_RENDERING, RenderingHints.VALUE_COLOR_RENDER_QUALITY);
        g2.setRenderingHint(RenderingHints.KEY_DITHERING, RenderingHints.VALUE_DITHER_ENABLE);
        g2.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g2.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
        return g2;
    }
}
