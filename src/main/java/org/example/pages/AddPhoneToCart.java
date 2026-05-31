package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AddPhoneToCart extends BasePage {

    public AddPhoneToCart(WebDriver driver) {
        super(driver);
    }

    public void clickAddToCart(String buttonText) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        String xpath = String.format(
                "//button[normalize-space()='%1$s'] | //a[normalize-space()='%1$s'] | //*[@role='button'][normalize-space()='%1$s']",
                buttonText
        );

        WebElement button = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath)));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true); arguments[0].click();", button);
    }

    public String getPrice() {
        WebElement price = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("span.actualText")));
        return price.getText();
    }

}