package gui;

import org.matheclipse.core.eval.ExprEvaluator;

public class Math {

    public static ExprEvaluator exprEvaluator = new ExprEvaluator();

    public String fixBrackets (String function) {
        int brackets = 0;
        for (char c : function.toCharArray()) {
            if (c == '(') brackets++;
            else if (c == ')') brackets--;
        }
        for (int i = 0; i < brackets; i++) function = function + ")";
        if (brackets >= 1) System.out.println("Corrected bracketing");
        return function;
    }

}
