package pl.warszawa19115.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MultiReportWorkflowTest extends BaseTest {

    @Test
    public void multipleReportsFlow() {
        LoginPage loginPage = new LoginPage(driver);
        HomePage homePage = new HomePage(driver);
        ReportFormPage formPage = new ReportFormPage(driver);

        loginPage.login("testuser", "testpassword");

        homePage.openReportForm();
        formPage.fillReport("Infrastruktura", "Awaria oświetlenia ulicznego", "Warszawa, ul. Jasna 12");
        formPage.submit();
        Assert.assertTrue(formPage.isSuccessVisible(), "Pierwsze zgłoszenie nie zostało dodane");

        homePage.openReportForm();
        formPage.fillReport("Środowisko", "Dzikie wysypisko śmieci", "Warszawa, ul. Czysta 5");
        formPage.submit();
        Assert.assertTrue(formPage.isSuccessVisible(), "Drugie zgłoszenie nie zostało dodane");

        homePage.openReportForm();
        formPage.fillReport("Ruch drogowy", "Uszkodzony znak stop", "Warszawa, ul. Zielona 9");
        formPage.submit();
        Assert.assertTrue(formPage.isSuccessVisible(), "Trzecie zgłoszenie nie zostało dodane");

        homePage.openHistory();
        driver.findElement(By.id("filter-category")).sendKeys("Infrastruktura");
        driver.findElement(By.id("filter-submit")).click();
        Assert.assertTrue(driver.getPageSource().contains("Awaria oświetlenia"), "Nie znaleziono zgłoszenia po filtrze");

        Assert.assertTrue(driver.getPageSource().contains("Oczekuje"), "Brak statusu oczekującego");
        Assert.assertTrue(driver.getPageSource().contains("Zarejestrowano"), "Brak statusu zarejestrowanego");
    }
}
