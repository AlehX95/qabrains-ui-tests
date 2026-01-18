package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.qameta.allure.*;
import io.qameta.allure.testng.Tag;
import pages.HomePage;
import pages.RegistrationPage;

@Epic("User Management")
@Feature("Registration")
@Owner("Alejandro")
@Tag("negative")
public class RegistrationNegativeTest extends BaseTest {

  private HomePage home;
  private RegistrationPage register;

  @BeforeMethod
  public void navigate() {
    home = new HomePage(driver);
    home.visit("https://practice.qabrains.com/");
    register = home.goToRegistrationPage();
  }

  @Test(description = "Empty full name shows required field error")
  @Story("Validation messages")
  @Severity(SeverityLevel.NORMAL)
  @Description("Submits the form with empty full name and verifies the required field error is shown.")
  public void emptyFullNameShowsError() {
    register.typeFullName("");
    register.clickSignup();

    Assert.assertEquals(register.getFullNameErrorMessage(), "Name is a required field");
    Assert.assertFalse(register.isRegistrationSuccessful(),
        "Form should not advance when full name is empty.");
  }

  @Test(description = "Short full name should not allow registration")
  @Story("Validation messages")
  @Severity(SeverityLevel.NORMAL)
  @Description("Attempts signup with a too-short full name and verifies registration is not successful.")
  public void shortFullNameShowsError() {
    register.typeFullName("A");
    register.clickSignup();

    Assert.assertFalse(register.isRegistrationSuccessful(),
        "Form should not advance when short name is input.");
  }

  @Test(description = "Empty country shows required field error")
  @Story("Validation messages")
  @Severity(SeverityLevel.NORMAL)
  @Description("Submits the form without selecting a country and verifies the required field error is shown.")
  public void emptyCountryShowsError() {
    register.clickSignup();

    Assert.assertEquals(register.getCountryErrorMessage(), "Country is a required field");
    Assert.assertFalse(register.isRegistrationSuccessful(),
        "Form should not advance when country is empty.");
  }

  @Test(description = "Empty account shows required field error")
  @Story("Validation messages")
  @Severity(SeverityLevel.NORMAL)
  @Description("Submits the form without selecting an account type and verifies the required field error is shown.")
  public void emptyAccountShowsError() {
    register.clickSignup();

    Assert.assertEquals(register.getAccountErrorMessage(), "Account is a required field");
    Assert.assertFalse(register.isRegistrationSuccessful(),
        "Form should not advance when Account is empty.");
  }

  @Test(description = "Empty email shows required field error")
  @Story("Validation messages")
  @Severity(SeverityLevel.NORMAL)
  @Description("Submits the form with empty email and verifies the required field error is shown.")
  public void emptyEmailShowsError() {
    register.typeEmail("");
    register.clickSignup();

    Assert.assertEquals(register.getEmailErrorMessage(), "Email is a required field");
    Assert.assertFalse(register.isRegistrationSuccessful(),
        "Form should not advance when Email is empty.");
  }

  @Test(description = "Invalid email should not allow registration")
  @Story("Validation messages")
  @Severity(SeverityLevel.NORMAL)
  @Description("Attempts signup with an invalid email format and verifies registration is not successful.")
  public void invalidEmailShowsError() {
    register.typeEmail("email1234");
    register.clickSignup();

    Assert.assertFalse(register.isRegistrationSuccessful(),
        "Form should not advance when invalid email is input.");
  }

  @Test(description = "Empty password shows required field error")
  @Story("Validation messages")
  @Severity(SeverityLevel.NORMAL)
  @Description("Submits the form with empty password and verifies the required field error is shown.")
  public void emptyPasswordShowsError() {
    register.typePassword("");
    register.clickSignup();

    Assert.assertEquals(register.getPasswordErrorMessage(), "Password is a required field");
    Assert.assertFalse(register.isRegistrationSuccessful(),
        "Form should not advance when Password is empty.");
  }

  @Test(description = "Short password should not allow registration")
  @Story("Validation messages")
  @Severity(SeverityLevel.NORMAL)
  @Description("Attempts signup with a short password and verifies registration is not successful.")
  public void shortPasswordShowsError() {
    register.typePassword("pass1");
    register.clickSignup();

    Assert.assertFalse(register.isRegistrationSuccessful(),
        "Form should not advance when short password is input.");
  }

  @Test(description = "Empty confirm password shows required field error")
  @Story("Validation messages")
  @Severity(SeverityLevel.NORMAL)
  @Description("Submits the form with empty confirm password and verifies the required field error is shown.")
  public void emptyConfirmPasswordShowsError() {
    register.typeConfirmPassword("");
    register.clickSignup();

    Assert.assertEquals(register.getConfirmPasswordErrorMessage(), "Confirm Password is required");
    Assert.assertFalse(register.isRegistrationSuccessful(),
        "Form should not advance when Confirm Password is empty.");
  }

  @Test(description = "Unmatched passwords should not allow registration")
  @Story("Validation messages")
  @Severity(SeverityLevel.NORMAL)
  @Description("Attempts signup with mismatching password/confirm password and verifies registration is not successful.")
  public void unmatchPasswordShowsError() {
    register.typeEmail("test@mail.com");
    register.typePassword("Password123");
    register.typeConfirmPassword("password");
    register.clickSignup();

    Assert.assertFalse(register.isRegistrationSuccessful(),
        "Form should not advance when Confirm password doesnt match with password.");
  }
}


	/*@AfterMethod
	public void tearDown() {
		driver.quit();
	}*/
