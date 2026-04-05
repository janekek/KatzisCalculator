package data;

import main.Main;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Objects;

public class FileLoader {

    public static File getFile (String path) {
        String mainPath = (Main.class.getProtectionDomain().getCodeSource().getLocation().getPath().replaceFirst("/", ""));
        File f = (new File(mainPath)).getParentFile();
        try {
            return new File(f.getCanonicalPath() + "/res/" + path);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

//    public static File getFile(String path) {
//        try {
//            return new File(Objects.requireNonNull(Main.class.getResource("/" + path)).toURI());
//        } catch (URISyntaxException e) {
//            e.printStackTrace();
//            return null;
//        }
//    }

}