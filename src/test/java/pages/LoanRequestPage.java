package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoanRequestPage {

    WebDriver driver;

    public LoanRequestPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(linkText = "Request Loan")
    WebElement requestLoanLink;

    @FindBy(id = "amount")
    WebElement loanAmount;

    @FindBy(id = "downPayment")
    WebElement downPayment;

    @FindBy(id = "fromAccountId")
    WebElement fromAccount;

    @FindBy(css = "input.button")
    WebElement applyNowBtn;

    @FindBy(xpath = "//h1[contains(text(),'Loan Request Processed')]")
    WebElement loanProcessedHeader;

    @FindBy(xpath = "//p[contains(text(),'Congratulations')]")
    WebElement confirmationText;

    public void requestLoan(String amount, String downPay) {

        requestLoanLink.click();

        loanAmount.clear();
        loanAmount.sendKeys(amount);

        downPayment.clear();
        downPayment.sendKeys(downPay);

        Select account = new Select(fromAccount);
        account.selectByIndex(0);

        applyNowBtn.click();
    }

    public boolean isLoanApproved() {
    	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
 		wait.until(ExpectedConditions.visibilityOf(loanProcessedHeader));
    	System.out.println(loanProcessedHeader.getText());
        return loanProcessedHeader.isDisplayed();
    }
}
