package main;

import data.ImageLoader;
import enums.ButtonType;
import enums.Mode;
import gui.Gui;

public class Main {

    public static void main(String[] args) {

        Mode.updateMode(Mode.MATH);
        ButtonType.initialize();
        ImageLoader.initialize();
        Gui.create();

    }

}
