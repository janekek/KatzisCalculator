package io;

import enums.Mode;
import gui.Gui;

import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;

public class MouseListener implements java.awt.event.MouseListener, MouseMotionListener, MouseWheelListener {

    public static int globalMouseX, globalMouseY;

    @Override
    public void mouseClicked(MouseEvent e) {
        Gui.draw.drawables.forEach(drawable -> {
            if (drawable.mode() == Mode.currentMode()) drawable.handleMouseClicked(e);
        });
    }

    @Override
    public void mousePressed(MouseEvent e) {
        Gui.draw.drawables.forEach(drawable -> {
            if (drawable.mode() == Mode.currentMode()) drawable.handleMousePressed(e);
        });
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        Gui.draw.drawables.forEach(drawable -> {
            if (drawable.mode() == Mode.currentMode()) drawable.handleMouseReleased(e);
        });
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        Gui.draw.drawables.forEach(drawable -> {
            if (drawable.mode() == Mode.currentMode()) drawable.handleMouseEntered(e);
        });
    }

    @Override
    public void mouseExited(MouseEvent e) {
        Gui.draw.drawables.forEach(drawable -> {
            if (drawable.mode() == Mode.currentMode()) drawable.handleMouseExited(e);
        });
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        globalMouseX = e.getX();
        globalMouseY = e.getY();
        Gui.draw.drawables.forEach(drawable -> {
            if (drawable.mode() == Mode.currentMode()) drawable.handleMouseDragged(e);
        });
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        globalMouseX = e.getX();
        globalMouseY = e.getY();
        Gui.draw.drawables.forEach(drawable -> {
            if (drawable.mode() == Mode.currentMode()) drawable.handleMouseMoved(e);
        });
    }

    @Override
    public void mouseWheelMoved(MouseWheelEvent e) {
        Gui.draw.drawables.forEach(drawable -> {
            if (drawable.mode() == Mode.currentMode()) drawable.handleMouseWheelMoved(e);
        });
    }
}
