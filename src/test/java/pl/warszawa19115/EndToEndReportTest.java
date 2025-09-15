package pl.warszawa19115.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class EndToEndReportTest extends BaseTest {

    @Test
    public void fullReportFlow() {
        LoginPage loginPage = new LoginPage(driver);
        HomePage homePage = new HomePage(driver);
        ReportFormPage formPage = new ReportFormPage(driver);

        loginPage.login("testuser", "testpassword");

        homePage.searchReport("uszkodzona latarnia");
        Assert.assertTrue(driver.getPageSource().contains("uszkodzona latarnia"), "Nie znaleziono zgłoszenia");

        homePage.openReportForm();
        formPage.fillReport("Infrastruktura", "Zniszczona ławka w parku", "Warszawa, ul. Zielona 5");
        formPage.submit();
        Assert.assertTrue(formPage.isSuccessVisible(), "Nie pojawił się komunikat o sukcesie");

        homePage.openReportForm();
        formPage.submit();
        Assert.assertTrue(formPage.isErrorVisible(), "Brak walidacji przy pustym formularzu");

        homePage.openHistory();
        Assert.assertTrue(driver.getPageSource().contains("Zniszczona ławka w parku"), "Zgłoszenie nie pojawiło się w historii");

        homePage.logout();
        Assert.assertTrue(driver.getPageSource().contains("Zaloguj"), "Nie udało się wylogować");
    }
}
