package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoanRequestPage;
import pages.LoginPage;
import utilities.BaseClass;

public class LoanRequestTest extends BaseClass {

    @Test(priority = 4)
    public void verifyLoanRequest() {

        LoginPage login = new LoginPage(driver);
        login.login(getUserName(), getPassword()); 

        LoanRequestPage loan = new LoanRequestPage(driver);
        loan.requestLoan("5000", "1000");

        Assert.assertTrue(loan.isLoanApproved(),
                "Loan request failed!");
    }
}
