package org.example.Config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;



public class ConfigAPI {

    public static final String API_KEY;

    static {
        Properties props = new Properties();
        try {
            var inputStream = ConfigAPI.class.getClassLoader().getResourceAsStream("config.properties");
            if (inputStream == null) {
                throw new RuntimeException("No se pudo encontrar config.properties en el classpath.");
            }
            props.load(inputStream);
            API_KEY = props.getProperty("API_KEY");
        } catch (IOException e) {
            throw new RuntimeException("Error cargando config.properties", e);
        }
    }
}
