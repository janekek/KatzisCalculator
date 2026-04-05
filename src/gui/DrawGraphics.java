package gui;

import data.ImageLoader;
import enums.FunctionPoint;
import enums.Mode;
import io.Button;
import org.imgscalr.Scalr;
import utils.Class;
import utils.Utils;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseWheelEvent;
import java.util.ArrayList;
import java.util.HashMap;

public class DrawGraphics extends Class implements Drawable{

    public int zoom = 0, cursorPosition;
    public Button fxButton, derivativeButton, secondDerivativeButton, integralButton, resetButton;
    public String input;
    public Thread thread;
    public Rectangle bounds;
    public Rectangle box;
    public Function function, derivative, secondDerivative, integral;
    public ArrayList<Function> functions;
    public static int dx = 0, dy = 0;
    private static int x, y;
    public static FunctionPoint nearest = null;
    public static Function nearestFunction = null;

    public boolean isCE, isCalculating;

    @Override
    public void draw(Graphics2D g) {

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

        //isCalculating
        if (isCalculating) {
            g.setFont(DrawUtils.getFont(15f));
            g.setColor(new Color(143, 143, 143));
            g.drawString("Calculating...", Gui.width - g.getFontMetrics().stringWidth("Calculating...") - 10, 60);
        }

        //DrawInformationAboutInput
        g.setColor(new Color(255,255,255));
        g.setFont(DrawUtils.getFont(15f));
        g.drawString("Use x as functional variable", 20, 135);

        //DrawAllAboutGraph --- --- --- --- --- --- --- --- ---
        Rectangle oldClip = g.getClipBounds();
        g.setClip(box);
        g.translate(box.x, box.y);

        //DrawGraphBackground
        g.setColor(new Color(15, 26, 33, 157));
        g.fillRect(0,0,box.width, box.height);

        System.out.println("zoom:" + zoom);

        //draw lines
        g.setFont(DrawUtils.getFont(13f));
        g.setColor(new Color(22, 50, 192,150));

        int x = Integer.parseInt("" + exprEvaluator.eval("Ceiling(" + box.height + "/(50*2^(" + zoom + "/4)))"));
        int unitsX = Integer.parseInt(exprEvaluator.eval("Ceiling(" + x + "*2^(Floor("+zoom+"/4)))") + "");

        for (int i = 0; i < unitsX/2+2; i++) {
            g.drawLine(0, (int) ((int) (box.height / 2 + extUnit() * i) + dy % extUnit()), box.width, (int) ((int) (box.height / 2 + extUnit() * i) + dy % extUnit()));
            g.drawLine(0, (int) ((int) (box.height / 2 - extUnit() * i) + dy % extUnit()), box.width, (int) ((int) (box.height / 2 - extUnit() * i) + dy % extUnit()));
        }

        int y = Integer.parseInt("" + exprEvaluator.eval("Ceiling(" + box.width + "/(50*2^(" + zoom + "/4)))"));
        int unitsY = Integer.parseInt(exprEvaluator.eval("Ceiling(" + y + "*2^(Floor("+zoom+"/4)))") + "");
        for (int i = 0; i < unitsY/2+2; i++) {
            g.drawLine((int) ((int) (box.width / 2 + extUnit() * i) + dx % extUnit()), 0, (int) ((int) (box.width / 2 + extUnit() * i) + dx % extUnit()), box.height);
            g.drawLine((int) ((int) (box.width / 2 - extUnit() * i) + dx % extUnit()), 0, (int) ((int) (box.width / 2 - extUnit() * i) + dx % extUnit()), box.height);
        }

        //Zahlen
        g.setColor(Color.white);
        for (int i = 0; i < unitsX/2+2; i++) {
            g.drawLine(box.width/2-3 + dx, (int) ((int) (box.height / 2 + extUnit() * i) + dy % extUnit()), box.width/2+3 + dx, (int) ((int) (box.height / 2 + extUnit() * i) + dy % extUnit()));
            g.drawLine(box.width/2-3 + dx, (int) ((int) (box.height / 2 - extUnit() * i) + dy % extUnit()), box.width/2+3 + dx, (int) ((int) (box.height / 2 - extUnit() * i) + dy % extUnit()));

            String numberA;
            if (dy < 0) numberA = exprEvaluator.eval("(-" + i + "+Ceiling(" + dy/extUnit() + "))*1/2^(Floor(" + zoom + "/4))") + "";
            else numberA = exprEvaluator.eval("(-" + i + "+Floor(" + dy/extUnit() + "))*1/2^(Floor(" + zoom + "/4))") + "";
            if (!numberA.equalsIgnoreCase("0"))
                g.drawString(numberA, box.width/2 - g.getFontMetrics().stringWidth(numberA) - 5 + dx, (int) ((int) (box.height / 2 + extUnit() * i) + dy % extUnit()) + g.getFontMetrics().getHeight()/4);
            else g.drawString(numberA, box.width/2 - g.getFontMetrics().stringWidth(numberA) - 5 + dx, (int) ((int) (box.height / 2 + extUnit() * i) + dy % extUnit()) + g.getFontMetrics().getHeight()/4 + 12);


            String numberB;
            if (dy < 0) numberB = exprEvaluator.eval("(" + i + "+Ceiling(" + dy/extUnit() + "))*1/2^(Floor(" + zoom + "/4))") + "";
            else numberB = exprEvaluator.eval("(" + i + "+Floor(" + dy/extUnit() + "))*1/2^(Floor(" + zoom + "/4))") + "";
            if (!numberB.equalsIgnoreCase("0"))
                g.drawString(numberB, box.width/2 - g.getFontMetrics().stringWidth(numberB) - 5 + dx, (int) ((int) (box.height / 2 - extUnit() * i) + dy % extUnit()) + g.getFontMetrics().getHeight()/4);
            else g.drawString(numberB, box.width/2 - g.getFontMetrics().stringWidth(numberB) - 5 + dx, (int) ((int) (box.height / 2 - extUnit() * i) + dy % extUnit()) + g.getFontMetrics().getHeight()/4 + 12);

        }

        for (int i = 0; i < unitsX/2+2; i++) {
            g.drawLine((int) ((int) (box.width / 2 + extUnit() * i) + dx % extUnit()), box.height/2-3 + dy, (int) ((int) (box.width / 2 + extUnit() * i) + dx % extUnit()), box.height/2+3 + dy);
            g.drawLine((int) ((int) (box.width / 2 - extUnit() * i) + dx % extUnit()), box.height/2-3 + dy, (int) ((int) (box.width / 2 - extUnit() * i) + dx % extUnit()), box.height/2+3 + dy);

            String numberA;
            if (dx < 0) numberA = exprEvaluator.eval("(-" + i + "-Ceiling(" + dx/extUnit() + "))*1/2^(Floor(" + zoom + "/4))") + "";
            else numberA = exprEvaluator.eval("(-" + i + "-Floor(" + dx/extUnit() + "))*1/2^(Floor(" + zoom + "/4))") + "";
            if (!numberA.equalsIgnoreCase("0"))
                g.drawString(numberA, (int) ((int) (box.width / 2 - extUnit() * i) + dx % extUnit()) - g.getFontMetrics().stringWidth(numberA)/2, box.height/2 + g.getFontMetrics().getHeight() + dy);

            String numberB;
            if (dx < 0) numberB = exprEvaluator.eval("(" + i + "-Ceiling(" + dx/extUnit() + "))*1/2^(Floor(" + zoom + "/4))") + "";
            else numberB = exprEvaluator.eval("(" + i + "-Floor(" + dx/extUnit() + "))*1/2^(Floor(" + zoom + "/4))") + "";
            if (!numberB.equalsIgnoreCase("0"))
                g.drawString(numberB, (int) ((int) (box.width / 2 + extUnit() * i) + dx % extUnit()) - g.getFontMetrics().stringWidth(numberB)/2, box.height/2 + g.getFontMetrics().getHeight() + dy);
        }

        //drawAxis
        g.setColor(new Color(255,255,255));
        g.drawLine(0,box.height/2 + dy, box.width, box.height/2 + dy);
        g.drawLine(box.width/2 + dx,0, box.width/2 + dx, box.height);

        //drawGraphs
        g.setStroke(new BasicStroke(2f));
        if (function.isVisible()) function.draw(g, box, zoom, dx, dy);
        if (derivative.isVisible()) derivative.draw(g, box, zoom, dx, dy);
        if (secondDerivative.isVisible()) secondDerivative.draw(g, box, zoom, dx, dy);
        if (integral.isVisible()) integral.draw(g, box, zoom, dx, dy);

        g.setClip(oldClip);

        //DrawButtons + Information
        g.translate(-box.x, -box.y);
        g.setStroke(new BasicStroke(2f));
        g.setFont(DrawUtils.getFont(10f));
        g.setColor(new Color(255,255,255));

        fxButton.performDraw(g);
        derivativeButton.performDraw(g);
        secondDerivativeButton.performDraw(g);
        integralButton.performDraw(g);
        resetButton.performDraw(g);

        //Draw the nearest mouse point on the graph
        if (nearest != null) {
            FunctionPoint fp = nearest;
            g.setColor(nearestFunction.color);
            g.fillOval(fp.getX() - 3 + dx, (int) (fp.getY() - 3 + dy), 6, 6);
            g.setColor(Color.white);
            g.setFont(DrawUtils.getFont(13f));

            try {
                String fx = exprEvaluator.eval("(" + fp.getX() + "-" + (box.width/2+box.x) + ")/(50*2^(" + zoom + "/4))") + "";
                String fy = exprEvaluator.eval(nearestFunction.function.replace("x", "(" + fx + ")")) + "";
                g.drawString("f: " + exprEvaluator.eval(nearestFunction.function), fp.getX() + dx, (int) (fp.getY() + dy + 15));
                g.drawString("x: " + exprEvaluator.eval("N(" + fx + ")"), fp.getX() + dx, (int) (fp.getY() + dy + 25));
                g.drawString("y: " + exprEvaluator.eval("N(" + fy + ")"), fp.getX() + dx, (int) (fp.getY() + dy + 35));
            } catch (Exception ignored) {
            }

        }

    }

    public void onActionButtonDraw (Graphics2D g, Rectangle bounds, Function function, boolean condition, String text, int x, int y) {
        g.setColor(function.getColor());
        g.draw(bounds);
        if (condition) {
            g.drawImage(ImageLoader.check2, bounds.x, bounds.y, bounds.width, bounds.height, null);
            g.drawLine(Gui.width - 50, Gui.height + y, Gui.width - 27, Gui.height + y);
            g.setColor(new Color(255,255,255));
            g.drawString(text, Gui.width + x, Gui.height + y);
        }
    }

    public double oneUnit () {
        return Double.parseDouble("" + exprEvaluator.eval("N((50*2^(" + zoom + "/4)))"));
    }
    public double extUnit() {
        return Double.parseDouble("" + exprEvaluator.eval("N(50*2^(" + zoom + "/4)" + "*1/2^(Floor("+zoom+"/4)))"));
    }

    @Override
    public void initializeDraw(Graphics2D g) {

        box = new Rectangle(20,150,Gui.width - 40, Gui.height - 170);

        input = "x^2";
        bounds = new Rectangle(20, 150, Gui.width - 40, Gui.height - 170);
        thread = new Thread(() -> {});

        function = new Function(input, new Color(60, 175, 28));
        derivative = new Function(exprEvaluator.eval("D(" + input + ",x)") + "", new Color(143, 18, 18));
        secondDerivative = new Function(exprEvaluator.eval("D(D(" + input + ",x),x)") + "", new Color(133, 17, 162));
        integral = new Function(exprEvaluator.eval("Integrate(" + input + ",x)") + "", new Color(43, 132, 208));

        functions = new ArrayList<>();
        functions.add(function);
        functions.add(derivative);
        functions.add(secondDerivative);
        functions.add(integral);

        function.visible = true;

        fxButton = new Button(() -> new Rectangle(20, Gui.height - 40, 20, 20), () -> Mode.currentMode() == Mode.GRAPHICS);
        fxButton.setOnClickListener(bounds -> {
            function.changeVisibility();
            Gui.draw.repaint();
        });
        fxButton.setDraw((g1, bounds) -> onActionButtonDraw(g1, bounds, function, function.isVisible(), "f(x)", -80, -60));

        derivativeButton = new Button(() -> new Rectangle(45, Gui.height - 40, 20, 20), () -> Mode.currentMode() == Mode.GRAPHICS);
        derivativeButton.setOnClickListener(bounds -> {
            derivative.changeVisibility();
            Gui.draw.repaint();
        });
        derivativeButton.setDraw((g1, bounds) -> onActionButtonDraw(g1, bounds, derivative, derivative.isVisible(), "Derivative", -115, -50));

        secondDerivativeButton = new Button(() -> new Rectangle(70, Gui.height - 40, 20, 20), () -> Mode.currentMode() == Mode.GRAPHICS);
        secondDerivativeButton.setOnClickListener(bounds -> {
            secondDerivative.changeVisibility();
            Gui.draw.repaint();
        });
        secondDerivativeButton.setDraw((g1, bounds) -> onActionButtonDraw(g1, bounds, secondDerivative, secondDerivative.isVisible(),"Second Derivative", -155, -40));

        integralButton = new Button(() -> new Rectangle(95, Gui.height - 40, 20, 20), () -> Mode.currentMode() == Mode.GRAPHICS);
        integralButton.setOnClickListener(bounds -> {
            integral.changeVisibility();
            Gui.draw.repaint();
        });
        integralButton.setDraw((g1, bounds) -> onActionButtonDraw(g1, bounds, integral, integral.isVisible(),"Integral", -103, -30));

        resetButton = new Button(() -> new Rectangle(Gui.width - 40,  bounds.y, 20, 20), () -> Mode.currentMode() == Mode.GRAPHICS);
        resetButton.setOnClickListener(bounds -> {
            zoom = 0;
            dx = 0;
            dy = 0;
            Gui.draw.repaint();
        });
        resetButton.setDraw((g1, bounds) -> g1.drawImage(Scalr.resize(ImageLoader.resetImg, Scalr.Method.AUTOMATIC, bounds.width, bounds.height), bounds.x, bounds.y, null));

        Gui.draw.repaint();

    }

    @Override
    public void update() {

    }
    @Override
    public Mode mode() {
        return Mode.GRAPHICS;
    }

    @Override
    public void handleMouseDragged(MouseEvent e) {
        if (Utils.isInRectangle(bounds, e.getX(), e.getY())) {
            dx += e.getX() - x;
            dy += e.getY() - y;
            x = e.getX();
            y = e.getY();
            Gui.draw.repaint();
        }
    }

    @Override
    public void handleMousePressed(MouseEvent e) {
        x = e.getX();
        y = e.getY();
    }

    @Override
    public void handleMouseMoved(MouseEvent e) {

        if (Utils.isInRectangle(bounds, e.getX(), e.getY())) {

            HashMap<FunctionPoint, Function> nearestToEachGraph = new HashMap<>();

            for (Function function : functions) {
                if (!function.isVisible()) continue;
                ArrayList<FunctionPoint> functionPoints = new ArrayList<>();
                function.list.forEach((x, y) -> functionPoints.add(new FunctionPoint((int) (x + (float) box.width / 2 + box.x), y + (float) box.height / 2 + box.y)));
                nearestToEachGraph.put(Utils.findClosest(functionPoints, e.getX() - dx, e.getY() - dy), function);
            }

            if (!nearestToEachGraph.isEmpty()) {
                nearest = Utils.findClosest(new ArrayList<>(nearestToEachGraph.keySet()), e.getX() - dx, e.getY() - dy);
                nearestFunction = nearestToEachGraph.get(nearest);

                int radius = 40;
                //sqrt(dx^2 + dy^2) <= radius
                if (!exprEvaluator.eval("sqrt(((" + (e.getX() - dx) + ")-(" + nearest.getX() + "))^2+((" + (e.getY() - dy) + ")-(" + nearest.getY() + "))^2) <=" + radius).toString().equalsIgnoreCase("TRUE")) {
                    nearest = null;
                    nearestFunction = null;
                }
            }

        }
    }

    @Override
    public void handleMouseWheelMoved(MouseWheelEvent e) {
        if (e.getWheelRotation() == 1) {
            zoom --;
        } else zoom ++;
        performEXE();
    }

    @Override
    public void handleKeyPressed (KeyEvent e) {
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

    public void performEXE() {

        input = math.fixBrackets(input);

        isCalculating = true;
        Gui.draw.repaint();

        function.setFunction(input);
        derivative.setFunction(exprEvaluator.eval("D(" + input + ",x)") + "");
        secondDerivative.setFunction(exprEvaluator.eval("D(D(" + input + ",x),x)") + "");
        integral.setFunction(exprEvaluator.eval("Integrate(" + input + ",x)") + "");

        isCalculating = false;
        Gui.draw.repaint();

    }

    public void expandInput (String s) {
        if (isCE) {
            input = s;
            isCE = false;
        } else input = input.substring(0, cursorPosition) + s + input.substring(cursorPosition);
        cursorPosition += s.length();
    }

    public void performC () {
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
