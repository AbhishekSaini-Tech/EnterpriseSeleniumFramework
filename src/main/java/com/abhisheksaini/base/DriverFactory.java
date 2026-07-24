package com.abhisheksaini.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

import com.abhisheksaini.utilities.ConfigReader;

public class DriverFactory
{
    //We are keeping the driver instance as static so that it can be shared across all the classes in the project. 
    // This is a singleton pattern implementation for WebDriver.
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    /* public static void createDriver()
    {
        WebDriverManager.chromedriver().setup();
        driver.set(new ChromeDriver());
    } */
    
    //
    public static void createDriver()
    {
        String browser = ConfigReader.getProperty("browser"); // Retrieve the browser type from the Config.properties file
        
        switch (browser.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                driver.set(new ChromeDriver());
                break;
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver.set(new FirefoxDriver());
                break;
            case "edge":
                WebDriverManager.edgedriver().setup();
                driver.set(new EdgeDriver());
                break;
            case "safari":
                WebDriverManager.safaridriver().setup();
                driver.set(new SafariDriver());
                break;
            default:
                throw new IllegalArgumentException("Unsupported browser: " + browser);
            
        }
    }

    public static WebDriver getDriver()
    { 
        return driver.get();
    }

    public static void quitDriver()
    {
        if(driver!=null)
        {
            driver.get().quit();
            driver.remove(); // Remove the driver instance from ThreadLocal to avoid memory leaks
        }
    }
}