package Test_360.tests;

import Test_360.base.BaseTest;
import Test_360.pages.LoginPage;

public class LoginTest extends BaseTest {
    private static final String BASE_URL = "https://customerassistanceplatform.dev.uz.spaceneobank.loc/contact";

    public static void main(String[] args) {
        LoginTest test = new LoginTest();
        try {
            test.setUp();
            driver.get(BASE_URL);

            LoginPage loginPage = new LoginPage(driver, wait);
            loginPage.login();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            test.tearDown();
        }
    }
}
