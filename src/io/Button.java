package io;

import gui.Gui;
import utils.Class;
import utils.Utils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.util.ArrayList;

public class Button extends Class {

    private final PlasticBounds plasticBounds;
    private final PlasticBoolean existing;
    private OnClickListener onClickListener;
    private OnHoverListener onHoverListener;
    private OnUnHoverListener onUnHoverListener;
    private OnDraw onDraw;
    private OnDescriptionDraw onDescriptionDraw;
    private OnHoverDraw onHoverDraw;
    private int expand = 0;
    private boolean isHovered = false, showDescription = false;

    private static final ArrayList<Button> buttons = new ArrayList<>();

    //Constructor
    public Button(PlasticBounds plasticBounds, PlasticBoolean conditionalExisting) {
        this.plasticBounds = plasticBounds;
        this.existing = conditionalExisting;
        this.onClickListener = null;
        this.onHoverListener = null;
        this.onUnHoverListener = null;
        this.onDraw = null;
        this.onDescriptionDraw = null;
        buttons.add(this);
    }

    public void setDraw(OnDraw onDraw) {
        this.onDraw = onDraw;
    }

    public void setDescriptionDraw(OnDescriptionDraw onDescriptionDraw) {
        this.onDescriptionDraw = onDescriptionDraw;
    }

    public void setHoverDraw(OnHoverDraw onHoverDraw) {
        this.onHoverDraw = onHoverDraw;
    }

    public void setOnClickListener (OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    public void setOnHoverListener (OnHoverListener onHoverListener, OnUnHoverListener onUnHoverListener) {
        this.onHoverListener = onHoverListener;
        this.onUnHoverListener = onUnHoverListener;
    }

    public void setExpand (int expand) {
        this.expand = expand;
    }

    public void performDraw (Graphics2D g) {
        if (this.onDraw != null) {
            this.onDraw.onDraw(g, getBounds());
        }
        if (this.onDescriptionDraw != null && showDescription) {
            this.onDescriptionDraw.onDescriptionDraw(g, getBounds());
        }
    }

    public void performDescriptionDraw (Graphics2D g) {
        if (showDescription)
            this.onDescriptionDraw.onDescriptionDraw(g, getBounds());
    }

    public void performHoverDraw (Graphics2D g) {
        if (this.onHoverDraw != null)
            this.onHoverDraw.onHoverDraw(g, getBounds());
    }

    public void performOnClick () {
        Gui.draw.repaint();
        if (this.onClickListener != null)
            this.onClickListener.onClickListener(getBounds());
    }

    public void performOnHover () {
        if (this.onHoverListener != null)
            this.onHoverListener.onHoverListener(getBounds());
    }

    public void performOnUnHover () {
        if (this.onUnHoverListener != null)
            this.onUnHoverListener.onUnHoverListener(getBounds());
    }

    public Rectangle getBounds() {
        if (isHovered) return new Rectangle((int) (plasticBounds.bounds().getX() - expand), (int) (plasticBounds.bounds().getY() - expand),
                plasticBounds.bounds().width + 2*expand, plasticBounds.bounds().height + 2*expand);
        else return plasticBounds.bounds();
    }

    public PlasticBoolean getExisting() {
        return existing;
    }

    //Interfaces
    public interface OnDraw {
        void onDraw(Graphics2D g, Rectangle bounds);
    }
    public interface OnDescriptionDraw {
        void onDescriptionDraw(Graphics2D g, Rectangle bounds);
    }
    public interface OnHoverDraw {
        void onHoverDraw (Graphics2D g, Rectangle bounds);
    }
    public interface PlasticBounds {
        Rectangle bounds ();
    }
    public interface OnClickListener {
        void onClickListener(Rectangle bounds);
    }
    public interface OnHoverListener {
        void onHoverListener(Rectangle bounds);
    }
    public interface OnUnHoverListener {
        void onUnHoverListener(Rectangle bounds);
    }
    public interface PlasticBoolean {
        boolean exists();
    }

    public static class ButtonListener implements MouseListener, MouseMotionListener {

        public static void initialize(JFrame jFrame) {
            ButtonListener buttonListener = new ButtonListener();
            jFrame.addMouseListener(buttonListener);
            jFrame.addMouseMotionListener(buttonListener);
        }

        public void performHoverEvent(MouseEvent e) {
            buttons.forEach(button -> {
                if (button.getExisting().exists() && Utils.isInRectangle(button.getBounds(), e.getX(), e.getY())) {
                    if (!button.isHovered) {
                        button.isHovered = true;
                    }
                    button.performOnHover();
                } else {
                    if (button.isHovered) {
                        button.isHovered = false;
                    }
                    if (button.showDescription) {
                        button.showDescription = false;
                    }
                    button.performOnUnHover();
                }
                Gui.draw.repaint();
            });
        }

        @Override
        public void mouseReleased(MouseEvent e) {
            buttons.forEach(button -> {
                if (button.getExisting().exists() && Utils.isInRectangle(button.getBounds(), e.getX(), e.getY())) {
                    switch (e.getButton()) {
                        case MouseEvent.BUTTON1 -> button.performOnClick();
                        case MouseEvent.BUTTON3 -> {
                            System.out.println(2);
                            button.showDescription = true;
                            Gui.draw.repaint();
                        }
                    }
                }
            });
        }

        @Override
        public void mouseMoved(MouseEvent e) {
            performHoverEvent(e);
        }

        @Override
        public void mouseClicked(MouseEvent e) {
        }

        @Override
        public void mousePressed(MouseEvent e) {
        }

        @Override
        public void mouseEntered(MouseEvent e) {

        }
        @Override
        public void mouseExited(MouseEvent e) {

        }
        @Override
        public void mouseDragged(MouseEvent e) {
            performHoverEvent(e);
        }

    }

}
