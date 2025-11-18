package Test_360.tests;

import Test_360.base.BaseTest;
import Test_360.pages.LoginPage;
import Test_360.pages.ContactPage;

public class SearchContactTest extends BaseTest {
    private static final String BASE_URL = "https://customerassistanceplatform.dev.uz.spaceneobank.loc/contact";
    private static final String PHONE_NUMBER = "955111114";

    public static void main(String[] args) {
        SearchContactTest test = new SearchContactTest();
        try {
            test.setUp();
            driver.get(BASE_URL);

            LoginPage loginPage = new LoginPage(driver, wait);
            ContactPage contactPage = new ContactPage(driver, wait);

            loginPage.login();
            contactPage.searchContact(PHONE_NUMBER);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            test.tearDown();
        }
    }
}
