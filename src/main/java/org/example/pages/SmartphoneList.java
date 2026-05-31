package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SmartphoneList extends BasePage {

    public SmartphoneList(WebDriver driver) {
        super(driver);
    }

    public void clickDeviceByName(String deviceName) {
        String escaped = deviceName.replace("\"", "\\\"");
        WebElement device = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("a[aria-label*=\"" + escaped + "\"]")));
        device.click();
    }
}
