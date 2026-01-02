package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TransferFundsPage {
	
	WebDriver driver;

    @FindBy(linkText = "Transfer Funds")
    WebElement menuTransfer;

    @FindBy(id = "amount")
    WebElement txtAmount;

    @FindBy(id = "fromAccountId")
    WebElement fromAccount;

    @FindBy(id = "toAccountId")
    WebElement toAccount;

    @FindBy(css = "input.button")
    WebElement btnTransfer;

    @FindBy(xpath = "//h1[contains(text(),'Transfer Complete')]")
    public WebElement successMsg;

    public TransferFundsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void transferMoney(String amount) {
        menuTransfer.click();
        txtAmount.sendKeys(amount);
        btnTransfer.click();
    }

    public boolean isTransferSuccess() {
    	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(successMsg));
        return successMsg.isDisplayed();
    }

}
