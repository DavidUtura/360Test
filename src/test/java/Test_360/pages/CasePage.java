package Test_360.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class CasePage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By newCaseButton = By.xpath(".//span[normalize-space()='New Case']");
    private By createCaseButton = By.xpath(".//span[normalize-space()='Create Case']");
    private By successPopup = By.xpath("//span[contains(text(),'Case Created Successfully')]");

    public CasePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void createCase() throws InterruptedException {
        WebElement newCaseButtonElement = wait.until(ExpectedConditions.elementToBeClickable(newCaseButton));
        newCaseButtonElement.click();

        String[][] dropdowns = {
                {"productId", "3"},
                {"categoryId", "1"},
                {"reasonId", "1"},
                {"subReasonId", "1"},
                {"assigneesGroupId", "1"}
        };

        for (String[] dropdown : dropdowns) {
            String formControlName = dropdown[0];
            int index = Integer.parseInt(dropdown[1]);
            selectCaseDropdown(formControlName, index);
        }

        clickCreateCase();
    }

    private void selectCaseDropdown(String formControlName, int itemIndex) throws InterruptedException {
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//crm-select[@formcontrolname='" + formControlName + "']//nz-select-search")
        ));
        dropdown.click();
        Thread.sleep(1300);

        WebElement option = driver.findElement(By.xpath("//nz-option-item[" + itemIndex + "]"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", option);
        Thread.sleep(1300);
    }

    private void clickCreateCase() throws InterruptedException {
        WebElement createCaseButtonElement = wait.until(ExpectedConditions.elementToBeClickable(createCaseButton));
        createCaseButtonElement.click();
        Thread.sleep(1300);

        WebElement successPopupElement = wait.until(ExpectedConditions.visibilityOfElementLocated(successPopup));
        String actualText = successPopupElement.getText().trim();

        System.out.println(actualText);
        Assert.assertEquals(actualText, "Case Created Successfully", "❌ Popup text does not match!");
    }
}
