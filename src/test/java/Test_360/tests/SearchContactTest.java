package Test_360.tests;

import Test_360.base.BaseTest;
import Test_360.pages.LoginPage;
import Test_360.pages.ContactPage;
import org.testng.annotations.Test;

public class SearchContactTest extends BaseTest {

    private static final String BASE_URL =
            "https://customerassistanceplatform.dev.uz.spaceneobank.loc/contact";
    private static final String PHONE_NUMBER = "955111114";

    @Test
    public void searchContactFlow() throws InterruptedException {

        // 1️⃣ გახსნა
        driver.get(BASE_URL);

        // 2️⃣ Login
        LoginPage loginPage = new LoginPage(driver, wait);
        loginPage.login();

        // 3️⃣ Contact-ს მოძებნა
        ContactPage contactPage = new ContactPage(driver, wait);
        contactPage.searchContact(PHONE_NUMBER);
    }
}
