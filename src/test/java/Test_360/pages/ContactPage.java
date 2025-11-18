package Test_360.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class ContactPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By searchInput = By.cssSelector("input[placeholder='Search..']");
    private By searchButton = By.cssSelector("button[type='submit']");
    private By contactLink = By.xpath("//a[contains(@href, '/contact/')]");

    public ContactPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void searchContact(String phoneNumber) {
        WebElement inputField = wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));
        inputField.sendKeys(phoneNumber);

        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();

        WebElement contact = wait.until(ExpectedConditions.visibilityOfElementLocated(contactLink));
        String actualText = contact.getText().trim();
        contact.click();

        Assert.assertEquals(actualText, phoneNumber, "❌ Contact phone number does not match!");
    }
}
