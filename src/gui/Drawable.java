package gui;

import enums.Mode;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;

public interface Drawable {
    void draw(Graphics2D g);
    void initializeDraw (Graphics2D g);
    void update();
    default void handleMouseMoved(MouseEvent e) {}
    default void handleMouseClicked(MouseEvent e) {}
    default void handleMousePressed(MouseEvent e) {}
    default void handleMouseReleased(MouseEvent e) {}
    default void handleMouseEntered(MouseEvent e) {}
    default void handleMouseExited(MouseEvent e) {}
    default void handleMouseDragged(MouseEvent e) {}
    default void handleMouseWheelMoved(MouseWheelEvent e) {}
    default void handleKeyTyped(KeyEvent e) {}
    default void handleKeyPressed(KeyEvent e) {}
    default void handleKeyReleased(KeyEvent e) {}

    Mode mode ();

}
