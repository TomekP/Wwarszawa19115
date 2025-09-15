package com.example.tests;

import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class ProfileEditingTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void shouldEditUserProfile() {
        driver.get("https://moja.warszawa19115.pl");

        driver.findElement(By.linkText("Zaloguj")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login")));
        driver.findElement(By.id("login")).sendKeys("twoj_login");
        driver.findElement(By.id("password")).sendKeys("twoje_haslo");
        driver.findElement(By.cssSelector("button[type='submit']")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".user-panel")));
        driver.findElement(By.linkText("Mój profil")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("phone")));
        WebElement phoneField = driver.findElement(By.name("phone"));
        phoneField.clear();
        phoneField.sendKeys("123456789");

        WebElement addressField = driver.findElement(By.name("address"));
        addressField.clear();
        addressField.sendKeys("Warszawa, ul. Testowa 5");

        driver.findElement(By.cssSelector("button.save-profile")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".save-confirmation")));
        Assertions.assertTrue(driver.getPageSource().contains("Zapisano zmiany"));
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}
