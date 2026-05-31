package org.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void acceptCookies() {
        WebElement cookies = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("didomi-notice-agree-button")));
        cookies.click();
    }

    public void hoverShop() {
        WebElement shop = driver.findElement(By.cssSelector("button[aria-haspopup='true']"));
        shop.click();

    }

    public void clickCart() {
        WebElement cart = driver.findElement(By.cssSelector("a[aria-label='Koszyk']"));
        cart.click();
    }
}
