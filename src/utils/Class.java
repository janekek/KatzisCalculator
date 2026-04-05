package utils;

import gui.Math;
import org.matheclipse.core.eval.ExprEvaluator;

import java.awt.*;

public class Class {

    public static ExprEvaluator exprEvaluator = new ExprEvaluator();

    public Math math = new Math();

    public interface PlasticCoordinate {
        Coordinate coordinate ();
    }
    public interface PlasticInteger {
        int integer();
    }
    public interface PlasticRectangle {
        Rectangle rectangle();
    }
    public interface PlasticString {
        String string();
    }
    public interface OnClickListener {
        void onClickListener();
    }

}
