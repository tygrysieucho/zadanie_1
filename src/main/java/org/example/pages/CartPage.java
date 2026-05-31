package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage extends BasePage {

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public String getPrice() {
        WebElement price = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("span[data-qa='BKT_Activation']")));
        return price.getText();
    }

    public boolean containsDevice(String deviceName) {
        WebElement device = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div[data-qa='BKT_ItemTitle0']")));
        return device.getText().contains(deviceName);
    }
}
