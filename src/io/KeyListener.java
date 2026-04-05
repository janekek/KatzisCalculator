package io;

import enums.Mode;
import gui.Gui;

import java.awt.event.KeyEvent;

public class KeyListener implements java.awt.event.KeyListener {

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
        Gui.draw.drawables.forEach(drawable -> {
            if (drawable.mode() == Mode.currentMode()) drawable.handleKeyPressed(e);
        });
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

}
