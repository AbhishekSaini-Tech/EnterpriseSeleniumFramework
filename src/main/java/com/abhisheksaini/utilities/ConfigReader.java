package com.abhisheksaini.utilities;

import java.util.Properties;
import java.io.InputStream;
import java.io.IOException;

public class ConfigReader {
  private static Properties properties = new Properties();

  static {
    // Load the properties file when the class is loaded
    try (InputStream input = ConfigReader.class
                            .getClassLoader()
                            .getResourceAsStream("config.properties"))
    {
        if(input == null) {
            throw new RuntimeException("Config.properties file not found in the resources folder.");
        }
        properties.load(input); // Load properties from the file

    }
    catch (IOException e) {
        throw new RuntimeException("Failed to load Config.properties file.");
    }
    }   

    public static String getProperty(String key){
        return properties.getProperty(key); // Retrieve the value for the given key, this getProperty method is different and part of Properties class.
    }
}
