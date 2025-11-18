package Test_360.tests;

import Test_360.base.BaseTest;
import Test_360.pages.LoginPage;
import Test_360.pages.ContactPage;
import Test_360.pages.CasePage;

public class CaseCreateTest extends BaseTest {
    private static final String BASE_URL = "https://customerassistanceplatform.dev.uz.spaceneobank.loc/contact";
    private static final String PHONE_NUMBER = "955111114";

    public static void main(String[] args) {
        CaseCreateTest test = new CaseCreateTest();
        try {
            test.setUp();
            driver.get(BASE_URL);

            LoginPage loginPage = new LoginPage(driver, wait);
            ContactPage contactPage = new ContactPage(driver, wait);
            CasePage casePage = new CasePage(driver, wait);

            loginPage.login();
            contactPage.searchContact(PHONE_NUMBER);
            casePage.createCase();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            test.tearDown();
        }
    }
}
