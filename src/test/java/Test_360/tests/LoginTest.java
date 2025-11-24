package Test_360.tests;

import Test_360.base.BaseTest;
import Test_360.pages.LoginPage;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    private static final String BASE_URL =
            "https://customerassistanceplatform.dev.uz.spaceneobank.loc/contact";

    @Test
    public void loginFlow() throws InterruptedException {

        driver.get(BASE_URL);

        LoginPage loginPage = new LoginPage(driver, wait);
        loginPage.login();
    }
}
