package com.abhisheksaini.tests;

import com.abhisheksaini.base.BaseTest;

import java.time.Duration;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import com.abhisheksaini.utilities.ConfigReader;

public class LaunchTest extends BaseTest {
    
    @Test
    public void launchTest() {
        driver.get("https://www.google.com");
        System.out.println("Title of the page is : " + driver.getTitle());
        WebDriverWait  expWait = new WebDriverWait(driver, Duration.ofSeconds(2));
        expWait.until(driver -> driver.getTitle().contains("Google")); // Wait for 2 seconds
    }

     @Test
    public void launchTest2() {
        driver.get("https://www.facebook.com");
        System.out.println("Title of the page is : " + driver.getTitle());
        try{
            //Thread.sleep(2000); // Wait for 2 seconds
            WebDriverWait  expWait = new WebDriverWait(driver, Duration.ofSeconds(5));
            expWait.until(driver -> driver.getTitle().contains("Facebook")); // Wait for 2 seconds
        } catch (Exception e) {
            e.printStackTrace();
        }
       
    }

    @Test
    public void launchTest3() {
        driver.get(ConfigReader.getProperty("browser2")); // Retrieve the URL from the Config.properties file
        
        WebDriverWait  expWait = new WebDriverWait(driver, Duration.ofSeconds(5));
        expWait.until(driver -> driver.getTitle().contains("Instagram")); // Wait for 2 seconds
        System.out.println("Title of the page is : " + driver.getTitle());
    }

}
