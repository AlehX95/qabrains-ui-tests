package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import dataproviders.RegistrationDataProvider;
import io.qameta.allure.*;
import io.qameta.allure.testng.Tag;
import pages.HomePage;
import pages.RegistrationPage;

@Epic("User Management")
@Feature("Registration")
@Owner("Alejandro")
@Tag("ddt")
public class RegistrationDataDrivenTest extends BaseTest {

  private HomePage home;
  private RegistrationPage register;

  @BeforeMethod
  public void navigate() {
    home = new HomePage(driver);
    home.visit("https://practice.qabrains.com/");
    register = home.goToRegistrationPage();
  }

  @Test(
      dataProvider = "registrationData",
      dataProviderClass = RegistrationDataProvider.class,
      description = "Data-driven: user can register successfully with multiple valid datasets"
  )
  @Story("Successful signup")
  @Severity(SeverityLevel.CRITICAL)
  @Description("Runs multiple valid registration datasets and verifies no validation errors and that the success message is displayed.")
  public void successfulRegistrationDDT(
      String fullName,
      String country,
      String accountType,
      String email,
      String password,
      String confirmPassword
  ) {

    stepFillRegistrationForm(fullName, country, accountType, email, password, confirmPassword);

    register.clickSignup();

    stepValidateNoErrors();

    Assert.assertTrue(register.isRegistrationSuccessful(),
        "Registration success message should be displayed.");
  }

  @Step("Fill registration form | fullName={fullName}, country={country}, accountType={accountType}, email={email}")
  private void stepFillRegistrationForm(
      String fullName,
      String country,
      String accountType,
      String email,
      String password,
      String confirmPassword
  ) {
    register.typeFullName(fullName);
    register.selectCountry(country);
    register.selectAccountType(accountType);
    register.typeEmail(email);
    register.typePassword(password);
    register.typeConfirmPassword(confirmPassword);
  }

  @Step("Validate no error messages are displayed")
  private void stepValidateNoErrors() {
    Assert.assertNull(register.getFullNameErrorMessage(), "Full Name error should not appear");
    Assert.assertNull(register.getCountryErrorMessage(), "Country error should not appear");
    Assert.assertNull(register.getAccountErrorMessage(), "Account type error should not appear");
    Assert.assertNull(register.getEmailErrorMessage(), "Email error should not appear");
    Assert.assertNull(register.getPasswordErrorMessage(), "Password error should not appear");
    Assert.assertNull(register.getConfirmPasswordErrorMessage(), "Confirm password error should not appear");
  }
}


	/*@AfterMethod
	public void tearDown() {
		driver.quit();
	}*/
