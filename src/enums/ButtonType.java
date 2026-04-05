package enums;

import data.ImageLoader;

import java.awt.*;
import java.util.Objects;

public enum ButtonType {

    NR_0, NR_1, NR_2, NR_3, NR_4, NR_5, NR_6, NR_7, NR_8, NR_9,
    OP_PLUS, OP_MINUS, OP_MULT, OP_DIVIDE, OP_FACTORAL, OP_POWER, OP_LOG, OP_SQRT,
    SYMBOL_EQUALS, SYBOL_BRACKET_OPEN, SYBOL_BRACKET_CLOSE, SYMBOL_KOMMA, SYMBOL_POINT,
    CONST_E, CONST_I, CONST_PI,
    TRIG_SIN, TRIG_COS, TRIG_TAN,
    VAR_X, VAR_Y, VAR_Z,
    FUNC_DERIVATIVE, FUNC_INTEGRAL, FUNC_SOLVE,
    EXE, C, CE, SECOND, EMPTY, ANS;

    public static Image integralImg, piImg, sumImg, divideImg, infinityImg, sqrtImg;

    public String getDisplayedText (boolean second) {
        String s = "";
        switch (this) {
            case C -> s = "C";
            case CE -> s = "CE";
            case EXE -> s = "EXE";
            case NR_0 -> s = "0";
            case NR_1 -> s = "1";
            case NR_2 -> s = "2";
            case NR_3 -> s = "3";
            case NR_4 -> s  = "4";
            case NR_5 -> s = "5";
            case NR_6 -> s = "6";
            case NR_7 -> s = "7";
            case NR_8 -> s = "8";
            case NR_9 -> s = "9";
            case OP_PLUS -> s = "+";
            case OP_MINUS -> s = "-";
            case OP_MULT -> s = "*";
            case OP_DIVIDE -> s = "/";
            case OP_POWER -> s = "^";
            case OP_LOG -> {
                if (second) s = "log()";
                else s = "ln()";
            }
            case OP_FACTORAL -> {
                if (second) s = "(n k)";
                else s = "!";
            }
            case OP_SQRT -> {
                if (second) s = "Cbrt()";
                else s = "Sqrt()";
            }
            case SYBOL_BRACKET_CLOSE -> s = ")";
            case SYBOL_BRACKET_OPEN -> s = "(";
            case SYMBOL_EQUALS -> {
                if (second) s = "abs";
                else s = "=";
            }
            case VAR_X -> s = "x";
            case VAR_Y -> {
                if (second) s = ">";
                else s = "y";
            }
            case VAR_Z -> {
                if (second) s = "<";
                else s = "z";
            }
            case CONST_PI -> {
                if(second) s = "{";
                else s = "pi";
            }
            case CONST_E -> {
                if(second) s = "infty";
                else s = "e";
            }
            case CONST_I -> {
                if(second) s = "}";
                else s = "i";
            }
            case TRIG_COS -> {
                if (second) s = "cos-1";
                else s = "cos()";
            }
            case TRIG_SIN -> {
                if (second) s = "sin-1";
                else s = "sin()";
            }
            case TRIG_TAN -> {
                if (second) s = "tan-1";
                else s = "tan()";
            }
            case FUNC_SOLVE -> {
                if (second) s = "mod";
                else s = "solve";
            }
            case FUNC_INTEGRAL -> {
                if (second) s = "sum";
                else s = "f(x)dx";
            }
            case FUNC_DERIVATIVE -> {
                if (second) s = "limit";
                else s = "d/dx";
            }
            case SECOND -> s = "2nd";
            case SYMBOL_KOMMA -> s = ",";
            case SYMBOL_POINT -> s = ".";
            case ANS -> s = "Ans";
            case EMPTY -> s = "";
        }
        return s;
    }

    public String getFunctionalText (boolean second) {
        String s = "";
        switch (this) {
            case C, EXE, CE, SECOND, EMPTY -> s = "";
            case NR_0 -> s = "0";
            case NR_1 -> s = "1";
            case NR_2 -> s = "2";
            case NR_3 -> s = "3";
            case NR_4 -> s  = "4";
            case NR_5 -> s = "5";
            case NR_6 -> s = "6";
            case NR_7 -> s = "7";
            case NR_8 -> s = "8";
            case NR_9 -> s = "9";
            case OP_PLUS -> s = "+";
            case OP_MINUS -> s = "-";
            case OP_MULT -> s = "*";
            case OP_DIVIDE -> s = "/";
            case OP_POWER -> s = "^";
            case OP_LOG -> {
                if (second) s = "log(";
                else s = "ln(";
            }
            case OP_FACTORAL -> {
                if (second) s = "Binomial(";
                else s = "!";
            }
            case OP_SQRT -> {
                if (second) s = "Cbrt(";
                else s = "Sqrt(";
            }
            case SYBOL_BRACKET_CLOSE -> s = ")";
            case SYBOL_BRACKET_OPEN -> s = "(";
            case SYMBOL_EQUALS -> {
                if (second) s = "Abs(";
                else s = "==";
            }
            case VAR_X -> s = "x";
            case VAR_Y -> {
                if (second) s = ">";
                else s = "y";
            }
            case VAR_Z -> {
                if (second) s = "<";
                else s = "z";
            }
            case CONST_PI -> {
                if(second) s = "{";
                else s = "Pi";
            }
            case CONST_E -> {
                if(second) s = "Infinity";
                else s = "E";
            }
            case CONST_I -> {
                if(second) s = "}";
                else s = "I";
            }
            case TRIG_COS -> {
                if (second) s = "ArcCos(";
                else s = "Cos(";
            }
            case TRIG_SIN -> {
                if (second) s = "ArcSin(";
                else s = "Sin(";
            }
            case TRIG_TAN -> {
                if (second) s = "ArcTan(";
                else s = "Tan(";
            }
            case FUNC_SOLVE -> {
                if (second) s = "Mod(";
                else s = "Solve(";
            }
            case FUNC_INTEGRAL -> {
                if (second) s = "sum(";
                else s = "Integrate(";
            }
            case FUNC_DERIVATIVE -> {
                if (second) s = "Limit(";
                else s = "D(";
            }
            case ANS -> s = "Ans";
            case SYMBOL_KOMMA -> s = ",";
            case SYMBOL_POINT -> s = ".";
        }
        return s;
    }

    public String getDescription (boolean second) {

        String s = "";

        switch (this) {

            case EMPTY, NR_0, NR_1, NR_2, NR_3, NR_4, NR_5, NR_6, NR_7, NR_8, NR_9, SYBOL_BRACKET_CLOSE, SYBOL_BRACKET_OPEN, VAR_X, VAR_Y, VAR_Z, SYMBOL_KOMMA, SYMBOL_POINT, EXE, SECOND -> s  = "";

            case C -> s = "Deletes the last character";
            case CE -> s = "Deletes entire input";

            case OP_PLUS -> s = "Addition";
            case OP_MINUS -> s = "Subtraction";
            case OP_MULT -> s = "Multiplication";
            case OP_DIVIDE -> s = "Division";
            case OP_POWER -> s = "Exponentiation";
            case OP_LOG -> {
                if (second) s = "Log(z) returns the natural logarithm of z. " +
                        "Log(base, z) get the logarithm of z for base base. " +
                        "For the natural logarithm functions Ln(x) or Log(x) the logarithms are taken with the natural base, E. To get a logarithm of a different base b, use Log(b, x), which is essentially a short-hand for Log(x)/Log(b). Other short-hands are Log10(x) for Log(x)/Log(10) and Log2(x) for Log(x)/Log(2).";
                else s = "Natural Logarithm";
            }
            case OP_FACTORAL -> {
                if (second) s = "Binomial(n, k) returns the binomial coefficient of the 2 integers n and k. ";
                else s = "n! returns the n factorial";
            }
            case OP_SQRT -> {
                if (second) s = "Cubic root";
                else s = "Square root";
            }
            case SYMBOL_EQUALS -> {
                if (second) s = "Absolute Value Usage: Abs(a)";
                else s = "==";
            }
            case CONST_PI -> {
                if(second) s = "";
                else s = "Constant Pi";
            }
            case CONST_E -> {
                if(second) s = "Infinity";
                else s = "Euler's number";
            }
            case CONST_I -> {
                if(second) s = "";
                else s = "Imaginary unit - internally converted to the complex number 0+1*i. I represents the imaginary number Sqrt(-1). I^2 will be evaluated to -1.";
            }
            case TRIG_COS -> {
                if (second) s = "Inverse cosine";
                else s = "Cosine";
            }
            case TRIG_SIN -> {
                if (second) s = "Inverse sine";
                else s = "Sine";
            }
            case TRIG_TAN -> {
                if (second) s = "Inverse tangent";
                else s = "Tangent";
            }
            case FUNC_SOLVE -> {
                if (second) s = "Euclidean division Mod(x,m) returns x modulo m";
                else s = "Solve(equations, vars) attempts to solve equations for the variables vars. It's important to use the == operator to define the equations";
            }
            case FUNC_INTEGRAL -> {
                if (second) s = "Sum(expr, {i, imin, imax}) evaluates the discrete sum of expr with i ranging from imin to imax. " +
                        "Sum(expr, {i, imax}) same as Sum(expr, {i, 1, imax}). " +
                        "Sum(expr, {i, imin, imax, di}) i ranges from imin to imax in steps of di. " +
                        "Sum(expr, {i, imin, imax}, {j, jmin, jmax}, ...) evaluates expr as a multiple sum, with {i, ...}, {j, ...}, ... being in outermost-to-innermost order.";
                else s = "Integrate(f, x) integrates f with respect to x. The result does not contain the additive integration constant. " +
                        "Integrate(f, {x,a,b}) computes the definite integral of f with respect to x from a to b.";
            }
            case FUNC_DERIVATIVE -> {
                if (second) s = "Limit(expr, x->x0) gives the limit of expr as x approaches x0 " +
                        "Limit(expr, x->x0, Direction->-1) gives the limit as x decreases in value approaching x0 (x approaches x0 \"from the right\" or \"from above\")" +
                        "Limit(expr, x->x0, Direction->1) gives the limit as x increases in value approaching x0 (x approaches x0 \"from the left\" or \"from below\")\n";
                else s = "D(f, x) gives the partial derivative of f with respect to x." +
                        "D(f, x, y, ...) differentiates successively with respect to x, y, etc. " +
                        "D(f, {x,n}) gives the multiple derivative of order n. D(f, {{x1, x2, ...}}) gives the vector derivative of f with respect to x1, x2, etc.\n";
            }
            case ANS -> s = "Uses your last result";
        }
        return s;
    }

    public Image getImage (boolean second) {
        Image img = null;
        switch (this) {
            case FUNC_INTEGRAL -> {
                if (second) img = sumImg;
                else img = integralImg;
            }
            case CONST_PI -> {
                if (!second)
                img = piImg;
            }
            case CONST_E -> {
                if (second) img = infinityImg;
            }
            case OP_SQRT -> {
                if (!second) img = sqrtImg;
            }
            case OP_DIVIDE -> img = divideImg;
        }
        return img;
    }

    public int getSize (boolean second) {
        int size;
        switch (this) {
            case FUNC_INTEGRAL -> {
                if (second) size = 20;
                else size = 30;
            }
            case CONST_PI -> size = 15;
            case OP_DIVIDE -> size = 20;
            default -> size = 25;
        }
        return size;
    }

    public static void initialize() {
        infinityImg = (Objects.requireNonNull(ImageLoader.getImage("signs/infinity.png"))).getScaledInstance(ButtonType.CONST_E.getSize(true), ButtonType.CONST_E.getSize(true), Image.SCALE_AREA_AVERAGING);
        sumImg = (Objects.requireNonNull(ImageLoader.getImage("signs/sum.png"))).getScaledInstance(ButtonType.FUNC_INTEGRAL.getSize(true), ButtonType.FUNC_INTEGRAL.getSize(true), Image.SCALE_AREA_AVERAGING);
        integralImg = (Objects.requireNonNull(ImageLoader.getImage("signs/integral.png"))).getScaledInstance(ButtonType.FUNC_INTEGRAL.getSize(false), ButtonType.FUNC_INTEGRAL.getSize(false), Image.SCALE_AREA_AVERAGING);
        piImg = (Objects.requireNonNull(ImageLoader.getImage("signs/pi.png"))).getScaledInstance(ButtonType.CONST_PI.getSize(false), ButtonType.CONST_PI.getSize(false), Image.SCALE_AREA_AVERAGING);
        divideImg = (Objects.requireNonNull(ImageLoader.getImage("signs/divide.png"))).getScaledInstance(ButtonType.OP_DIVIDE.getSize(false), ButtonType.OP_DIVIDE.getSize(false), Image.SCALE_AREA_AVERAGING);
        sqrtImg = (Objects.requireNonNull(ImageLoader.getImage("signs/sqrt.png"))).getScaledInstance(ButtonType.OP_SQRT.getSize(false), ButtonType.OP_SQRT.getSize(false), Image.SCALE_AREA_AVERAGING);

    }

}
