package Test_360.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By signInButton = By.xpath("//button[.//span[normalize-space()='Sign In with SSO']]");

    public LoginPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void login() throws InterruptedException {
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(signInButton));
        button.click();
    }
}
