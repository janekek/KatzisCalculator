package gui;

import data.FileLoader;
import data.ImageLoader;
import enums.Mode;
import io.Button;
import io.MouseListener;
import org.checkerframework.checker.units.qual.C;
import org.imgscalr.Scalr;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.Buffer;
import java.util.Objects;

import static data.ImageLoader.*;

public class DrawUtils implements Drawable {

    public Button exit;
    public static File font;
    public Button menu;

    private final Image background = ImageLoader.background.getScaledInstance(Gui.width, Gui.height, Image.SCALE_AREA_AVERAGING);
    private final Image background3 = ImageLoader.background3.getScaledInstance(Gui.width, Gui.height, Image.SCALE_AREA_AVERAGING);
    private Image calculatorImg;
    private final Image graphImg = ImageLoader.graphImg.getScaledInstance(20, 20, Image.SCALE_AREA_AVERAGING);

    public static Font getFont(float size) {
        try {
            return Font.createFont(Font.TRUETYPE_FONT, Objects.requireNonNull(font)).deriveFont(size);
        } catch (FontFormatException | IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void draw(Graphics2D g) {

        //Background
        switch (Mode.currentMode()) {
            case GRAPHICS -> g.drawImage(background3, 0, 0, null);
            case MATH -> g.drawImage(background, 0, 0, null);
        }


        //TopBar
        exit.performDraw(g);
        g.setFont(DrawUtils.getFont(15f));
        g.setColor(new Color(255, 255, 255));
        g.drawString("Calculator with CAS", 3 + exit.getBounds().height + 10, 18);

        g.drawImage(calculatorImg, 10, 5, exit.getBounds().height - 2*3, exit.getBounds().height - 2*3, null);

        //StatusTitle+MenuSymbol+MenuButton
        g.drawImage(graphImg, 15, 33, 20, 20, null);
        g.setColor(new Color(255,255,255));
        g.setFont(DrawUtils.getFont(30f));
        switch (Mode.currentMode()) {
            case MATH -> g.drawString("Calculator", 50, 50);
            case GRAPHICS -> g.drawString("Graphics", 50, 50);
        }

        //Mouse Cords
        g.setFont(DrawUtils.getFont(10f));
        g.setColor(new Color(255, 255, 255));
        String s = "x: " + MouseListener.globalMouseX + " y: " + MouseListener.globalMouseY;
        g.drawString(s, Gui.width - g.getFontMetrics().stringWidth(s)-10, Gui.height - g.getFontMetrics().getHeight());

    }

    @Override
    public void initializeDraw(Graphics2D g) {

        menu = new io.Button(() -> new Rectangle(15, 33, 20, 20), () -> true);
        menu.setOnClickListener(bounds -> Mode.updateMode(Mode.currentMode().next()));

        font = FileLoader.getFile("fonts/MonospaceBold.ttf");

        exit = new Button(() -> new Rectangle(Gui.width - 50, 0, 50, 25), () -> true);
        exit.setOnClickListener(bounds -> System.exit(0));
        final Color[] exitColor = {new Color(255, 0, 0, 0)};
        exit.setDraw((g1, bounds) -> {
            g1.setColor(exitColor[0]);
            g1.fill(bounds);
            drawInMiddleOfRect(g1, cross, bounds, 16, 16);
        });
        exit.setOnHoverListener(bounds -> exitColor[0] = new Color(255, 0, 0, 70), bounds -> exitColor[0] = new Color(255, 0, 0, 0));

        calculatorImg = ImageLoader.calculatorImg.getScaledInstance(exit.getBounds().height - 2*3, exit.getBounds().height - 2*3, Image.SCALE_AREA_AVERAGING);

    }

    public static void drawInMiddleOfRect (Graphics2D g, BufferedImage img, Rectangle bounds, int width, int height) {
        g.drawImage(img, bounds.x + bounds.width / 2 - width / 2, bounds.y + bounds.height / 2 - height / 2, width, height, null);
    }

    @Override
    public void update() {

    }

    @Override
    public Mode mode() {
        return null;
    }
}
