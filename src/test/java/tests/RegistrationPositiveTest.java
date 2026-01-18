package tests;



import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;

import org.testng.Assert;


import pages.HomePage;
import pages.RegistrationPage;

@Epic("User Management")
@Feature("Registration")
@Owner("Alejandro")
public class RegistrationPositiveTest extends BaseTest {

	//private WebDriver driver;
	//private Base base;
	private HomePage home;
	private RegistrationPage register;


	@BeforeMethod
	public void navigate() {
	    home = new HomePage(driver);
	    home.visit("https://practice.qabrains.com/");
	    register = home.goToRegistrationPage();
	}

	  @Test(description = "User can register successfully with valid data")
	  @Story("Successful signup")
	  @Severity(SeverityLevel.CRITICAL)
	  @Description("Fills the registration form with valid data and verifies that the success message is displayed.")
	public void testSuccesfullSignUp() {
		register.typeFullName("Ivan Alejandro Rosas Garcia");
		register.selectCountry("Mexico");
		register.selectAccountType("Engineer");
		register.typeEmail("alejandro.01@mail.com");
		register.typePassword("Pass1234");
		register.typeConfirmPassword("Pass1234");
		

		Assert.assertTrue(register.noErrorMessagesVisible(), "No error messages should be visible in positive test.");

		register.clickSignup();
		Assert.assertTrue(register.isRegistrationSuccessful(), "Registration success message should be displayed.");

	}


}
