package Test_360.tests;

import Test_360.base.BaseTest;
import Test_360.pages.LoginPage;
import Test_360.pages.ContactPage;
import Test_360.pages.CasePage;

public class MainTest extends BaseTest {
    private static final String BASE_URL = "https://customerassistanceplatform.dev.uz.spaceneobank.loc/contact";
    private static final String PHONE_NUMBER = "955111114";

    public static void main(String[] args) {
        MainTest test = new MainTest();
        try {
            test.setUp();
            driver.get(BASE_URL);

            // 1️⃣ Login
            LoginPage loginPage = new LoginPage(driver, wait);
            loginPage.login();

            // 2️⃣ Search Contact
            ContactPage contactPage = new ContactPage(driver, wait);
            contactPage.searchContact(PHONE_NUMBER);

            // 3️⃣ Create Case
            CasePage casePage = new CasePage(driver, wait);
            casePage.createCase();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            test.tearDown();
        }
    }
}
