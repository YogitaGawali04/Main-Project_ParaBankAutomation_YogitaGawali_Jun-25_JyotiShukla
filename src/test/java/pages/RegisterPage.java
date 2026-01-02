package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {

    WebDriver driver;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openRegisterPage() {
        driver.findElement(By.linkText("Register")).click();
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "customer.firstName")
    WebElement firstName;

    @FindBy(id = "customer.lastName")
    WebElement lastName;

    @FindBy(id = "customer.address.street")
    WebElement address;

    @FindBy(id = "customer.address.city")
    WebElement city;

    @FindBy(id = "customer.address.state")
    WebElement state;

    @FindBy(id = "customer.address.zipCode")
    WebElement zip;

    @FindBy(id = "customer.phoneNumber")
    WebElement phone;

    @FindBy(id = "customer.ssn")
    WebElement ssn;

    @FindBy(id = "customer.username")
    WebElement regUsername;

    @FindBy(id = "customer.password")
    WebElement regPassword;

    @FindBy(id = "repeatedPassword")
    WebElement confirmPassword;

    @FindBy(xpath = "//form[@id='customerForm']//input[@type='submit']")
    WebElement btnRegister;

    @FindBy(xpath = "//p[contains(text(),'Your account was created successfully')]")
    WebElement successMsg;

    public void register(String user, String pass) {

        firstName.sendKeys("Yogita");
        lastName.sendKeys("Gawali");
        address.sendKeys("Pune");
        city.sendKeys("Pune");
        state.sendKeys("MH");
        zip.sendKeys("411001");
        phone.sendKeys("9999999999");
        ssn.sendKeys("12345");

        regUsername.sendKeys(user);
        regPassword.sendKeys(pass);
        confirmPassword.sendKeys(pass);

        btnRegister.click();
    }

    public boolean isRegistrationSuccess() {
        return successMsg.isDisplayed();
    }
}
