package ogr.interface_graficar.utils;

import java.nio.file.Paths;

public class PathFXML {
    public static String pathBase() {
        return Paths.get("src/main/java/ogr/interface_graficar/view").toAbsolutePath().toString();
    }
}
