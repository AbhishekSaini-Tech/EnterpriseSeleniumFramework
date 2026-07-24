package com.abhisheksaini.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class GoogleHomePage extends BasePage{
private By searchBox = By.name("q");

    public GoogleHomePage(WebDriver driver){
       super(driver);
    }

    public void enterSearchText(String searchText)
    {
        driver.findElement(searchBox).sendKeys(searchText);
    }
}
