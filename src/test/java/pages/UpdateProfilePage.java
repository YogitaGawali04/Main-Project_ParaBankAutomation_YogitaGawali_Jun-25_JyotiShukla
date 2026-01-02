package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UpdateProfilePage {

    WebDriver driver;

    public UpdateProfilePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(linkText = "Update Contact Info")
    WebElement updateContactLink;

    @FindBy(id = "customer.address.street")
    WebElement address;

    @FindBy(id = "customer.phoneNumber")
    WebElement phone;

    @FindBy(css = "input.button")
    WebElement updateProfileBtn;

    @FindBy(xpath = "//h1[contains(text(),'Profile Updated')]")
    WebElement successMessage;

    public void updateProfile(String newAddress, String newPhone) {

        updateContactLink.click();

        address.clear();
        address.sendKeys(newAddress);

        phone.clear();
        phone.sendKeys(newPhone);

        updateProfileBtn.click();
    }

    public boolean isProfileUpdated() {
    	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
 		wait.until(ExpectedConditions.visibilityOf(successMessage));
 		
        return successMessage.isDisplayed();
    }

    public String getUpdatedAddress() {
        return address.getAttribute("value");
    }

    public String getUpdatedPhone() {
        return phone.getAttribute("value");
    }
}
