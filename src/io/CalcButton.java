package io;

import enums.ButtonType;
import io.Button;

import java.awt.*;

public class CalcButton extends Button {

    public Color color;
    public ButtonType buttonType;
    public boolean showDescription = false;

    public CalcButton(PlasticBounds plasticBounds, PlasticBoolean conditionalExisting, Color color, ButtonType buttonType) {
        super(plasticBounds, conditionalExisting);
        this.color = color;
        this.buttonType = buttonType;
    }

}
