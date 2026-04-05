package utils;

import gui.DrawUtils;
import gui.Gui;

import java.awt.*;
import java.awt.font.FontRenderContext;
import java.awt.font.TextLayout;

public class Text extends Class {

    public PlasticString text;
    private final PlasticCoordinate coordinate;
    private PlasticRectangle boundsInBetween;
    public float textSize, strokeSize;
    private Color textColor, outlineColor;
    private boolean drawInMiddle;

    public Text (PlasticString text, PlasticCoordinate plasticCoordinate, float textSize) {
        this.text = text;
        this.strokeSize = 0;
        this.textSize = textSize;
        this.textColor = Color.WHITE;
        this.outlineColor = Color.BLACK;
        this.boundsInBetween = null;
        this.coordinate = plasticCoordinate;
    }

    public void performDraw (Graphics2D g) {
        Graphics2D g2d = (Graphics2D) g.create();

        if (textColor != null) g2d.setColor(textColor);
        Color orr = g2d.getColor();
        FontMetrics fm = g2d.getFontMetrics();

        int posX = 0;
        int posY = 0;

        g2d.setFont(DrawUtils.getFont(textSize));

        if (drawInMiddle) {
            posX = (Gui.width - fm.stringWidth(text.string()) ) / 2;
            posY = ((Gui.height - fm.getHeight()) / 2) + fm.getHeight();
        }

        g2d.translate(posX + getCoordinate().getX(), posY + getCoordinate().getY());

        g2d.setColor(outlineColor);
        FontRenderContext frc = g2d.getFontRenderContext();
        TextLayout tl = new TextLayout(text.string(), g2d.getFont().deriveFont(g2d.getFont().getSize()), frc);
        Shape shape = tl.getOutline(null);
        g2d.setStroke(new BasicStroke(strokeSize));
        g2d.draw(shape);
        g2d.setColor(orr);
        g2d.fill(shape);

    }

    public Coordinate getCoordinate () {
        return this.coordinate.coordinate();
    }

    public Text drawInMiddle (boolean drawInMiddle) {
        this.drawInMiddle = drawInMiddle;
        return this;
    }

    public void setTextColor(Color textColor) {
        this.textColor = textColor;
    }

    public void setTextSize (float textSize) {
        this.textSize = textSize;
    }

    public void setBoundsInBetween (PlasticRectangle boundsInBetween) {
        this.boundsInBetween = boundsInBetween;
    }

    public void setStrokeSize (float strokeSize) {
        this.strokeSize = strokeSize;
    }

    public void setOutlineColor(Color outlineColor) {
        this.outlineColor = outlineColor;
    }
}
