package pl.warszawa19115;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class NotificationsTest extends BaseTest {

    @Test
    public void checkActiveCasesAndNotifications() {
        assertTrue(driver.getPageSource().contains("Twoje sprawy"));
        assertTrue(driver.getPageSource().contains("Powiadomienia"));
    }
}
