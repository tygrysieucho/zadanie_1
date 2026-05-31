package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Menu extends BasePage {

    public Menu(WebDriver driver) {
        super(driver);
    }

    public void clickSmartphonesWithoutContract() {
        WebElement link = driver.findElement(By.cssSelector("a[href*='hardwareOnlySale=true']"));
        link.click();
    }
}