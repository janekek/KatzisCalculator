package utils;

import enums.FunctionPoint;
import enums.GraphPoint;
import org.imgscalr.Scalr;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.HashMap;

public class Utils {

    public static boolean isInRectangle (Rectangle r, int x, int y) {
        return  (r.getX() <= x && x <= r.getX() + r.getWidth() && r.getY() <= y && y <= r.getY() + r.getHeight());
    }

    public static void drawImage (Graphics2D g, BufferedImage image, int x, int y, int width, int height) {
        g.drawImage(Scalr.resize(image, width, height), x, y, null);
    }

    public static boolean isInRectangle (Rectangle r, Rectangle s) {
        return isInRectangle(r, s.x, s.y);
    }

    public static void drawInMiddle (Graphics2D g, String text, Rectangle rectangle, int dx, int dy) {
        FontMetrics fm = g.getFontMetrics();
        int x = (rectangle.x + rectangle.width - ((rectangle.width - fm.stringWidth(text)) / 2) - fm.stringWidth(text));
        int y = rectangle.y + ((rectangle.height - fm.getHeight()) / 2) + fm.getAscent();
        g.drawString(text, x+dx, y+dy);
    }

    public static String replaceLast(String text, String regex, String replacement) {
        return text.replaceFirst("(?s)"+regex+"(?!.*?"+regex+")", replacement);
    }
    public static FunctionPoint findClosest(ArrayList<FunctionPoint> gp, int x, int y) {

        int left = 0;
        int right = gp.size() - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;
            if (gp.get(mid).getX() < x) left = mid + 1;
            else right = mid;
        }

        int closestIndex = left;
        double closestDistance = Math.sqrt(Math.pow(gp.get(closestIndex).getX() - x, 2) + Math.pow(gp.get(closestIndex).getY() - y, 2));
        int i = closestIndex - 1;
        int j = closestIndex + 1;
        while (i >= 0 && j < gp.size() && Math.abs(gp.get(j).getX() - x) <= Math.abs(gp.get(closestIndex).getX() - x)) {
            double distance = Math.sqrt(Math.pow(gp.get(j).getX() - x, 2) + Math.pow(gp.get(j).getY() - y, 2));
            if (distance < closestDistance) {
                closestIndex = j;
                closestDistance = distance;
            }
            j++;
            if (j < gp.size() && Math.abs(gp.get(j).getX() - x) <= Math.abs(gp.get(closestIndex).getX() - x)) {
                distance = Math.sqrt(Math.pow(gp.get(i).getX() - x, 2) + Math.pow(gp.get(i).getY() - y, 2));
                if (distance < closestDistance) {
                    closestIndex = i;
                    closestDistance = distance;
                }
                i--;
            }
        }
        while (i >= 0) {
            double distance = java.lang.Math.sqrt(java.lang.Math.pow(gp.get(i).getX() - x, 2) + java.lang.Math.pow(gp.get(i).getY() - y, 2));
            if (distance < closestDistance) {
                closestIndex = i;
                closestDistance = distance;
            }
            i--;
        }
        while (j < gp.size()) {
            double distance = java.lang.Math.sqrt(java.lang.Math.pow(gp.get(j).getX() - x, 2) + java.lang.Math.pow(gp.get(j).getY() - y, 2));
            if (distance < closestDistance) {
                closestIndex = j;
                closestDistance = distance;
            }
            j++;
        }
        return gp.get(closestIndex);
    }


}
