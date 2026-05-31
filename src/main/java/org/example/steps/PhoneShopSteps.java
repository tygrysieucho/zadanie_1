package org.example.steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.example.pages.AddPhoneToCart;
import org.example.pages.CartPage;
import org.example.pages.HomePage;
import org.example.pages.Menu;
import org.example.pages.SmartphoneList;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class PhoneShopSteps {

    private WebDriver driver;
    private HomePage homePage;
    private Menu menu;
    private SmartphoneList smartphoneList;
    private AddPhoneToCart addPhoneToCart;
    private CartPage cartPage;
    private String productPrice;

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
    }

    @After
    public void tearDown(io.cucumber.java.Scenario scenario) {
        if (scenario.isFailed()) {
            try {
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
                Path path = Paths.get("target", "screenshots", timestamp + "_failure.png");
                Files.createDirectories(path.getParent());
                Files.write(path, screenshot);
                System.out.println("Zrzut ekranu zapisany: " + path.toAbsolutePath());
            } catch (IOException e) {
                System.err.println("Nie udało się zapisać zrzutu: " + e.getMessage());
            }
        }
        driver.quit();
    }

    @Given("Otworz przegladarke")
    public void openBrowser() {
        homePage = new HomePage(driver);
    }

    @And("Przejdz na strone {string}")
    public void navigateToPage(String url) {
        homePage.open(url);
        homePage.acceptCookies();
    }

    @When("Z gornej belki wybierz Sklep")
    public void hoverShop() {
        homePage.hoverShop();
        menu = new Menu(driver);
    }

    @And("Kliknij {string} z sekcji {string}")
    public void clickMenuSection(String link, String section) {
        menu.clickSmartphonesWithoutContract();
        smartphoneList = new SmartphoneList(driver);
    }

    @And("Kliknij element z listy o nazwie {string}")
    public void clickDeviceFromList(String deviceName) {
        smartphoneList.clickDeviceByName(deviceName);
        addPhoneToCart = new AddPhoneToCart(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("t-mobile.pl/sklep"));
    }

    @Then("Kliknij {string}")
    public void clickAddToCart(String button) {
        productPrice = addPhoneToCart.getPrice();
        addPhoneToCart.clickAddToCart(button);
        cartPage = new CartPage(driver);
        String cartPrice = cartPage.getPrice();
        System.out.println("Cena produktu: " + productPrice);
        System.out.println("Cena w koszyku: " + cartPrice);
        Assertions.assertEquals(productPrice, cartPrice, "Ceny nie zgadzają się!");
    }

    @When("Przejdz na strone glowna T-Mobile")
    public void navigateToHomePage() {
        homePage.open("https://www.t-mobile.pl");
    }

    @And("Kliknij Koszyk")
    public void clickCart() {
        homePage.clickCart();
        cartPage = new CartPage(driver);
    }

    @Then("Koszyk zawiera urzadzenie {string}")
    public void verifyCartContainsDevice(String deviceName) {
        Assertions.assertTrue(cartPage.containsDevice(deviceName), "Koszyk nie zawiera urządzenia: " + deviceName);
    }
}