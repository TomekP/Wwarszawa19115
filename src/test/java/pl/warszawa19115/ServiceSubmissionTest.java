package com.example.tests;

import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class ServiceSubmissionTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void shouldSubmitNewServiceRequest() {
        driver.get("https://moja.warszawa19115.pl");

        driver.findElement(By.linkText("Zaloguj")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login")));
        driver.findElement(By.id("login")).sendKeys("twoj_login");
        driver.findElement(By.id("password")).sendKeys("twoje_haslo");
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".user-panel")));

        driver.findElement(By.linkText("Zgłoś sprawę")).click();

        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".category-item")));
        driver.findElements(By.cssSelector(".category-item")).get(0).click();  // wybiera pierwszą kategorię

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("title")));
        driver.findElement(By.name("title")).sendKeys("Zgłoszenie testowe");
        driver.findElement(By.name("description")).sendKeys("Opis zgłoszenia testowego generowanego przez Selenium.");
        driver.findElement(By.name("location")).sendKeys("Warszawa, ul. Przykładowa 1");

        WebElement fileInput = driver.findElement(By.name("attachment"));
        if (fileInput.isDisplayed()) {
            fileInput.sendKeys("C:\\Users\\User\\Desktop\\test.jpg");
        }

        driver.findElement(By.cssSelector("button[type='submit']")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".confirmation-message")));
        Assertions.assertTrue(driver.getPageSource().contains("Zgłoszenie zostało przesłane"));
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}
