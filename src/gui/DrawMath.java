package gui;

import data.ImageLoader;
import enums.ButtonType;
import enums.Mode;
import io.Button;
import org.imgscalr.Scalr;
import org.matheclipse.core.eval.ExprEvaluator;
import org.scilab.forge.jlatexmath.TeXConstants;
import org.scilab.forge.jlatexmath.TeXFormula;
import org.scilab.forge.jlatexmath.TeXIcon;
import io.CalcButton;
import utils.Class;
import utils.Utils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Arrays;

import static data.ImageLoader.*;

public class DrawMath extends Class implements Drawable{

    public static boolean isCE, isSolution, isCalculating, isSecond, isShowLaTeX, isError;
    public static ExprEvaluator exprEvaluator;
    public static String input, decResult, solution, solutionLatex, solutionML;
    public static ArrayList<CalcButton> buttons;
    public static io.Button showLaTeX;
    public static BufferedImage latexImg;
    public static int errorPosition, cursorPosition;

    private final Image fxImg = ImageLoader.fxImg.getScaledInstance(30, 30, Image.SCALE_AREA_AVERAGING);
    private final Image checkImg = ImageLoader.checkImg.getScaledInstance(30, 30, Image.SCALE_AREA_AVERAGING);

    @Override
    public void draw(Graphics2D g) {

        //fx image
        g.drawImage(fxImg, Gui.width - 40, 30, null);

        //inputBackground
        g.setColor(new Color(0, 44, 75, 150));
        g.fillRect(0, 65, Gui.width, 55);

        //DecResult
        g.setColor(new Color(255,255,255));
        g.setFont(DrawUtils.getFont(15f));
        g.drawString(decResult, 20, 205);
        //IncorrectSyntax
        if (isError) {
            g.setColor(new Color(255, 0, 0));
            g.drawString("Incorrect Syntax!", Gui.width - g.getFontMetrics().stringWidth("Incorrect Syntax!") - 10, 205);
        }
        //isCalculating
        if (isCalculating) {
            g.setColor(new Color(143, 143, 143));
            g.drawString("Calculating...", Gui.width - g.getFontMetrics().stringWidth("Calculating...") - 10, 60);
        }

        //DrawInput -> IfInputFieldIsTooLong + DrawCursor
        g.setColor(new Color(255,255,255));
        g.setFont(DrawUtils.getFont(25f));
        int length = g.getFontMetrics().stringWidth(input.substring(0, cursorPosition));
        if (20 + length >= Gui.width - 20) {
            g.drawString(input,20 - (length - Gui.width + 40),100);
            g.fillPolygon(new int[]{Gui.width - 20 - 5, Gui.width - 20, Gui.width - 20 + 5}, new int[]{75, 80, 75}, 3);
        } else {
            g.drawString(input,20,100);
            g.fillPolygon(new int[]{20 + length - 5, 20 + length + 5 - 5, 20 + length + 10 - 5}, new int[]{75, 80, 75}, 3);
        }

        // -> DrawErrorCursor
        if (isError) {
            g.setColor(new Color(255,0,0));
            g.setFont(DrawUtils.getFont(25f));
            int  errorLength = g.getFontMetrics().stringWidth(input.substring(0, errorPosition));
            if (20 + length >= Gui.width - 20) {
                int abs = (length - Gui.width + 40);
                g.fillPolygon(new int[]{20 + errorLength - 5 - abs, 20 + errorLength + 5 - 5 - abs, 20 + errorLength + 10 - 5 - abs}, new int[]{113, 108, 113}, 3);
            } else g.fillPolygon(new int[]{20 + errorLength - 5, 20 + errorLength + 5 - 5, 20 + errorLength + 10 - 5}, new int[]{113, 108, 113}, 3);
        }

        //DrawButtons
        g.setFont(DrawUtils.getFont(22f));
        for (CalcButton button : buttons) {
            if (button.buttonType == ButtonType.SECOND && !isSecond) g.setColor(new Color(91, 0, 115, 230));
            else if (button.buttonType == ButtonType.SECOND) g.setColor(new Color(134, 121, 0,230));
            else if (button.buttonType == ButtonType.EXE) g.setColor(new Color(0, 107, 66, 230));
            else g.setColor(button.color);
            g.fillRoundRect(button.getBounds().x, button.getBounds().y, button.getBounds().width, button.getBounds().height, 15, 15);
            g.setColor(new Color(255,255,255));
            if (button.buttonType.getImage(isSecond) != null) {

                g.drawImage(button.buttonType.getImage(isSecond),
                        button.getBounds().x + button.getBounds().width / 2 - button.buttonType.getSize(isSecond)/2,
                        button.getBounds().y + button.getBounds().height / 2 - button.buttonType.getSize(isSecond)/2,
                        null);
            } else {
                float size;
                switch (button.buttonType) {
                    case NR_0, NR_1, NR_2, NR_3, NR_4, NR_5, NR_6, NR_7, NR_8, NR_9 -> size = 30f;
                    default -> size = 22f;
                }
                g.setFont(DrawUtils.getFont(size));
                Utils.drawInMiddle(g, button.buttonType.getDisplayedText(isSecond), button.getBounds(), 0, 0);
            }
        }


        //Draw LaTeX
        g.setColor(new Color(0, 107, 66,150));
        g.fillRect(0, 130, Gui.width, 55);
        if (isShowLaTeX) {
//            g.drawImage(Scalr.resize(latexImg, Scalr.Method.ULTRA_QUALITY, 50 * latexImg.getWidth() / latexImg.getHeight(), 50), 20, 133, null);
            g.drawImage(latexImg.getScaledInstance(50 * latexImg.getWidth() / latexImg.getHeight(), 50, Image.SCALE_AREA_AVERAGING), 20, 133 , null);
        } else {
            g.setColor(new Color(255,255,255));
            g.setFont(DrawUtils.getFont(25f));
            g.drawString(solution, 20, 165);
        }

        //drawSolutionLatex
        if (isSolution) g.drawImage(checkImg, Gui.width - 30 - 10, 180, null);

        buttons.forEach(b -> b.performDescriptionDraw(g));

    }

    @Override
    public void initializeDraw(Graphics2D g) {

        solution = "0";
        isSolution = true;
        isCE = true;
        isShowLaTeX = false;
        createLaTeXImg("0");

        exprEvaluator = new ExprEvaluator();

        input = "0";
        decResult = "Decimal: 0";

        showLaTeX = new io.Button(() -> new Rectangle(Gui.width - 40, 30, 30, 30), () -> Mode.currentMode() == Mode.MATH);
        showLaTeX.setOnClickListener(bounds -> {
            isShowLaTeX = !isShowLaTeX;
            Gui.draw.repaint();
        });

        final int rows = 8, columns = 5, a = 230;
        buttons = new ArrayList<>();
        for (int x = 0; x < columns; x++) {
            for (int y = 0; y < rows; y++) {

                //setColor <= >= == != -> <- <== ==>
                Color color;
                if (x >= 1 && x <= 3 && y <= 3) color = new Color(0, 44, 75, 255);
                else color = new Color(0,0,0, a);

                //setText
                ButtonType type = ButtonType.EMPTY;
                switch (x) {
                    case 0 -> {
                        switch (y) {
                            case 0 -> type = ButtonType.VAR_X;
                            case 1 -> type = ButtonType.VAR_Y;
                            case 2 -> type = ButtonType.VAR_Z;
                            case 3 -> type = ButtonType.FUNC_DERIVATIVE;
                            case 4 -> type = ButtonType.FUNC_INTEGRAL;
                            case 5 -> type = ButtonType.FUNC_SOLVE;
                            case 6 -> type = ButtonType.SYMBOL_EQUALS;
                            case 7 -> type = ButtonType.SECOND;
                        }
                    }
                    case 1 -> {
                        switch (y) {
                            case 0 -> type = ButtonType.SYMBOL_KOMMA;
                            case 1 -> type = ButtonType.NR_1;
                            case 2 -> type = ButtonType.NR_4;
                            case 3 -> type = ButtonType.NR_7;
                            case 4 -> type = ButtonType.TRIG_SIN;
                            case 5 -> type = ButtonType.SYBOL_BRACKET_OPEN;
                            case 6 -> type = ButtonType.CONST_PI;
                            case 7 -> type = ButtonType.ANS;
                        }
                    }
                    case 2 -> {
                        switch (y) {
                            case 0 -> type = ButtonType.NR_0;
                            case 1 -> type = ButtonType.NR_2;
                            case 2 -> type = ButtonType.NR_5;
                            case 3 -> type = ButtonType.NR_8;
                            case 4 -> type = ButtonType.TRIG_COS;
                            case 5 -> type = ButtonType.SYBOL_BRACKET_CLOSE;
                            case 6 -> type = ButtonType.CONST_I;
                            case 7 -> type = ButtonType.OP_SQRT;
                        }
                    }
                    case 3 -> {
                        switch (y) {
                            case 0 -> type = ButtonType.SYMBOL_POINT;
                            case 1 -> type = ButtonType.NR_3;
                            case 2 -> type = ButtonType.NR_6;
                            case 3 -> type = ButtonType.NR_9;
                            case 4 -> type = ButtonType.TRIG_TAN;
                            case 5 -> type = ButtonType.OP_LOG;
                            case 6 -> type = ButtonType.CONST_E;
                            case 7 -> type = ButtonType.C;
                        }
                    }
                    case 4 -> {
                        switch (y) {
                            case 0 -> type = ButtonType.EXE;
                            case 1 -> type = ButtonType.OP_PLUS;
                            case 2 -> type = ButtonType.OP_MINUS;
                            case 3 -> type = ButtonType.OP_MULT;
                            case 4 -> type = ButtonType.OP_DIVIDE;
                            case 5 -> type = ButtonType.OP_POWER;
                            case 6 -> type = ButtonType.OP_FACTORAL;
                            case 7 -> type = ButtonType.CE;
                        }
                    }
                }
                int finalX = x, finalY = y, margin = 4;
                CalcButton button = new CalcButton(() -> new Rectangle(
                        finalX * Gui.width / columns + margin,
                        (int) (Gui.height - (finalY + 1) * Gui.height / (1.66 * rows) + margin) - 5,
                        Gui.width / columns - 2*margin,
                        (int) (Gui.height / (1.66 * rows) + margin - 2*margin)),
                        () -> Mode.currentMode() == Mode.MATH, color, type);

                button.setOnClickListener(bounds -> {
                    switch (button.buttonType) {
                        case SECOND -> isSecond = !isSecond;
                        case CE -> {
                            isError = false;
                            input = "0";
                            isCE = true;
                            cursorPosition = 0;
                        }
                        case C -> performC();
                        case EXE -> performEXE();
                        default -> expandInput(button.buttonType.getFunctionalText(isSecond));
                    }
                    Gui.draw.repaint();
                });
                button.setExpand(1);
                button.setOnHoverListener(bounds -> button.color = new Color(117, 117, 117, 179), bounds -> button.color = color);
                button.setDescriptionDraw((g1, bounds) -> {

                    String text = button.buttonType.getDescription(isSecond);
                    if (text.equalsIgnoreCase("")) return;

                    g1.setFont(DrawUtils.getFont(13f));
                    FontMetrics fontMetrics = g1.getFontMetrics();
                    int maxWidth = Gui.width; // maximum width of the text area
                    int lineHeight = fontMetrics.getHeight(); // height of one line of text

                    ArrayList<String> lines = new ArrayList<>();
                    lines.add("");

                    for (String word : text.split("\\s")) {
                        if (lines.get(lines.size()-1).length() != 0) {
                            if (fontMetrics.stringWidth(lines.get(lines.size() - 1) + " " + word) <= maxWidth) {
                                lines.set(lines.size() - 1, lines.get(lines.size() - 1) + " " + word);
                                continue;
                            } else lines.add("");
                        }

                        if (fontMetrics.stringWidth(word) <= maxWidth) {
                            lines.set(lines.size()-1, word);
                        } else {

                            ArrayList<String> characters = new ArrayList<>(Arrays.asList(word.split("")));
                            String s = "";
                            for (String c : characters) {
                                if (fontMetrics.stringWidth(s + c) <= maxWidth) s = s + c;
                                else {
                                    lines.set(lines.size()-1, s);
                                    lines.add("");
                                    s = c;
                                }
                            }
                            lines.set(lines.size()-1, s);
                        }
                    }

                    //Draw
                    g1.setColor(new Color(255,255,255, 230));
                    g1.fillRoundRect(0, bounds.y - lines.size()*lineHeight, Gui.width,lines.size()*lineHeight, 10, 10);

                    g1.setColor(new Color(0,0,0));

                    for (int i = 0; i < lines.size(); i++) {
                        g1.drawString(lines.get(i), Gui.width/2 - fontMetrics.stringWidth(lines.get(i)) / 2, bounds.y - 5 - (lines.size()-i-1)*lineHeight);
                    }
                });
                buttons.add(button);
            }
        }

    }

    @Override
    public void update() {
    }

    @Override
    public Mode mode() {
        return Mode.MATH;
    }

    @Override
    public void handleKeyPressed(KeyEvent e) {
        System.out.println(e.getKeyCode());
        switch (e.getKeyCode()) {
            case KeyEvent.VK_ESCAPE, 127 -> {
            }
            case 110 -> expandInput(".");
            case 130 -> expandInput("^");
            case 8 -> performC();
            case KeyEvent.VK_ENTER -> performEXE();

            case KeyEvent.VK_LEFT -> {
                if (cursorPosition> 0) cursorPosition--;
            }
            case KeyEvent.VK_RIGHT -> {
                if (cursorPosition < input.length() && !isCE) cursorPosition++;
            }
            default -> {
                if (e.getKeyChar() != KeyEvent.CHAR_UNDEFINED) expandInput(String.valueOf(e.getKeyChar()));
            }
        }
        Gui.draw.repaint();
    }

    public void performEXE () {
        isError = false;

        input = math.fixBrackets(input);

        System.out.println("Calculating...");
        new Thread(() -> {
            try {
                isCalculating = true;
                Gui.draw.repaint();

                solution = exprEvaluator.eval("" + input.replace("Ans", "( "+ solution + " )")) + "";
                decResult = "Decimal: " + exprEvaluator.eval("N(" + solution + ",5)");
                solutionLatex = "" + exprEvaluator.eval("TeXForm(" + solution + ")");
                solutionLatex = solutionLatex.replace("\\cdot", "");

                solutionML = "" + exprEvaluator.eval("MathMLForm(" + solution + ")");

                if (solutionLatex.startsWith("\\{") && solutionLatex.endsWith("\\}")) {
                    solutionLatex = solutionLatex.substring(1);
                    solutionLatex = Utils.replaceLast(solutionLatex, "\\}", "");
                }

                try{
                    createLaTeXImg(solutionLatex);
                } catch (Exception e) {
                    e.printStackTrace();
                }

                isSolution = true;
            } catch (Exception e) {
                e.printStackTrace();
                String reversedMsg = new StringBuilder(e.getLocalizedMessage()).reverse().toString();
                reversedMsg = reversedMsg.replaceFirst("\\^", "");
                errorPosition = 0;
                for (char c : reversedMsg.toCharArray()) {
                    if (c == ' ') errorPosition++;
                    else break;
                }
                isError = true;
                isSolution = false;
            } finally {
                isCalculating = false;
                Gui.draw.repaint();
                System.out.println("Finished");
            }
        }).start();

    }

    public static void createLaTeXImg (String solutionLatex) {

        TeXFormula teXFormula = new TeXFormula(solutionLatex);
        TeXIcon icon = teXFormula.createTeXIcon(TeXConstants.SCRIPT_NORMAL, 100, TeXFormula.SERIF, new Color(255,255,255));
        latexImg = new BufferedImage(icon.getIconWidth(), icon.getIconHeight(), BufferedImage.TYPE_4BYTE_ABGR);
        icon.paintIcon(new JLabel(), latexImg.getGraphics(), 0, 0);

    }

    public static void performC () {
        isError = false;
        String oldText = input;
        if (oldText.length() <= 1) {
            input = "0";
            isCE = true;
            cursorPosition = 0;
        } else {
            if (cursorPosition <= 0)  input = oldText.substring(1);
            else {
                input = oldText.substring(0, cursorPosition - 1) + oldText.substring(cursorPosition);
                cursorPosition --;
            }
        }
        if (input.length() < cursorPosition) cursorPosition = input.length();
    }

    public static void expandInput (String s) {
        isError = false;
        if (isCE) {
            input = s;
            isCE = false;
        } else {
            input = input.substring(0, cursorPosition) + s + input.substring(cursorPosition);
        }
        cursorPosition += s.length();
    }

}
