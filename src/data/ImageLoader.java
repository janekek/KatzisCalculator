package data;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;

public class ImageLoader {

    public static BufferedImage fxImg, checkImg, menuImg, closeImg,calculatorImg, background, background3, cross, check2, graphImg, resetImg;

    public static BufferedImage getImage(String path) {

        path = "/images/" + path;
        InputStream is = null;
        System.out.println(path);
        try {
            is = Objects.requireNonNull(FileLoader.getFile(path)).toURL().openStream();
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            assert is != null;
            return ImageIO.read(is);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static void initialize() {
        fxImg = invert(Objects.requireNonNull(ImageLoader.getImage("fx.png")));
        checkImg = getImage("check.png");
        check2 = getImage("check2.png");
        menuImg = invert(Objects.requireNonNull(ImageLoader.getImage("menu.png")));
        closeImg = getImage("close x.png");
        calculatorImg = invert(Objects.requireNonNull(getImage("calculator.png")));
        background = getImage("background.jpg");
        background3 = getImage("background3.jpg");
        cross = getImage("cross.png");
        graphImg = invert(getImage("menu.png"));
        resetImg = invert(getImage("reset.png"));
    }

    public static BufferedImage invert(BufferedImage image) {
        int width = image.getWidth();
        int height = image.getHeight();
        BufferedImage invertedImage = new BufferedImage(width, height, image.getType());

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int pixel = image.getRGB(x, y);
                int alpha = (pixel >> 24) & 0xff;
                int red = (pixel >> 16) & 0xff;
                int green = (pixel >> 8) & 0xff;
                int blue = pixel & 0xff;

                // Invert the colors
                red = 255 - red;
                green = 255 - green;
                blue = 255 - blue;

                // Combine the inverted colors into a new pixel
                pixel = (alpha << 24) | (red << 16) | (green << 8) | blue;
                invertedImage.setRGB(x, y, pixel);
            }
        }

        return invertedImage;
    }


}
