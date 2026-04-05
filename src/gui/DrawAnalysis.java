package gui;

import enums.Mode;

import static data.ImageLoader.*;
import static gui.Math.*;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;

public class DrawAnalysis implements Drawable {

    public static String input = "";
    public static int cursorPosition, errorPosition;
    public static boolean isCE, isSolution, isCalculating, isShowLaTeX, isError;
    public static BufferedImage latexImg;
    public static String domain, valueRange, xInc, yInc, derivative, integral, highPoint, lowPoint, turningPoint, saddlePoint, limit, symmetry;

    @Override
    public void draw(Graphics2D g) {
        //fx image
        g.drawImage(fxImg, Gui.width - 40, 30, 30, 30, null);

        //inputBackground
        g.setColor(new Color(0, 44, 75, 150));
        g.fillRect(0, 65, Gui.width, 55);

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

        //DrawInformationAboutInput
        g.setColor(new Color(255,255,255));
        g.setFont(DrawUtils.getFont(15f));
        g.drawString("Use x as a functional variable", 20, 135);

        //DrawOutput
        g.setColor(new Color(255,255,255));
        g.setFont(DrawUtils.getFont(20f));
        g.drawString("Domain:", 20, 180 + 0 * 25);
        g.drawString("Value range:", 20, 180 + 1 * 25);
        g.drawString("X intercept:", 20, 180 + 2 * 25);
        g.drawString("Y intercept:", 20, 180 + 3 * 25);
        g.drawString("Derivative:", 20, 180 + 4 * 25);
        g.drawString("Integral:", 20, 180 + 5 * 25);
        g.drawString("High point:", 20, 180 + 6 * 25);
        g.drawString("Low point:", 20, 180 + 7 * 25);
        g.drawString("Turning point:", 20, 180 + 8 * 25);
        g.drawString("Saddle point:", 20, 180 + 9 * 25);
        g.drawString("Limit:", 20, 180 + 10 * 25);
        g.drawString("Symmetry:", 20, 180 + 11 * 25);

        if (xInc != null) {
            g.drawString(domain, 200, 180 + 0 * 25);
            g.drawString(xInc, 200, 180 + 2 * 25);
            g.drawString(derivative, 200, 180 + 4 * 25);
            g.drawString(integral, 200, 180 + 5 * 25);
        }

    }

    @Override
    public void initializeDraw(Graphics2D g) {

    }

    @Override
    public void update() {

    }

    @Override
    public Mode mode() {
        return null;
    }

    @Override
    public void handleKeyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_ESCAPE, 127 -> {
            }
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

    public static void performEXE () {
        isError = false;
        new Thread(() -> {
            try {
                isCalculating = true;
                Gui.draw.repaint();

                //doStuff
                domain = "" + exprEvaluator.eval("Interval(" + input + ",x)");
                xInc = "" + exprEvaluator.eval("Solve(" + input + "==0,x)");
                derivative = "" + exprEvaluator.eval("D(" + input + ",x)");
                integral = "" + exprEvaluator.eval("Integrate(" + input + ",x)");
                System.out.println(xInc);

                isSolution = true;
            } catch (Exception e) {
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
            }
        }).start();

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

}
