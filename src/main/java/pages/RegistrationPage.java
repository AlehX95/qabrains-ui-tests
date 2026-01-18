package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.Base;
import io.qameta.allure.Step;

public class RegistrationPage extends Base {

	By fullNameInputField = By.id("name");
	By countryDropdown = By.id("country");
	By accountDropdown = By.id("account");
	By emailInputField = By.id("email");
	By passwordInputField = By.id("password");
	By confirmPasswordInputField = By.id("confirm_password");
	By signUpButton = By.xpath("//button[contains(text(),'Signup')]");
	By registrationSuccessMessage = By.xpath("//h2[contains(text(),'Registration Successful')]");

	// error messages locators
	By fullNameErrorMsg = By.xpath("//p[contains(text(),'Name is a required field')]");
	By selectCountryErrorMsg = By.xpath("//p[contains(text(),'Country is a required field')]");
	By selectAccountErrorMsg = By.xpath("//p[contains(text(),'Account is a required field')]");
	By emailErrorMsg = By.xpath("//p[contains(text(),'Email is a required field')]");
	By passwordErrorMsg = By.xpath("//p[contains(text(),'Password is a required field')]");
	By confirmPasswordErrorMsg = By.xpath("//p[contains(text(),'Confirm Password is required')]");

	public RegistrationPage(WebDriver driver) {
		super(driver);

	}

	// Fill input fields methods
	@Step("Type full name: {fullName}")
	public void typeFullName(String fullName) {
		logger.info("Typing Full Name: " + fullName);
		type(fullNameInputField, fullName);
	}


	@Step("Type email: {email}")
	public void typeEmail(String email) {
		logger.info("Typing Email: " + email);
		type(emailInputField, email);
	}

	@Step("Type password")
	public void typePassword(String password) {
		logger.info("Typing Password");
		type(passwordInputField, password);
	}

	@Step("Type confirm password")
	public void typeConfirmPassword(String confirmPassword) {
		logger.info("Typing Confirm Password");
		type(confirmPasswordInputField, confirmPassword);
	}

	// Select Country and Account Dropdown list methods

	@Step("Select country: {country}")
	public void selectCountry(String country) {
		logger.info("Selecting Country: " + country);
		Select select = new Select(findElement(countryDropdown));
		select.selectByVisibleText(country);
	}

	@Step("Select account type: {accountType}")
	public void selectAccountType(String accountType) {
		logger.info("Selecting Account Type: " + accountType);
		Select select = new Select(findElement(accountDropdown));
		select.selectByVisibleText(accountType);
	}

	// Click Sign in method

	@Step("Click Signup button")
	public void clickSignup() {
		logger.info("Clicking Signup button...");
		click(signUpButton);
	}

	// Negative methods for error messages String for DDT and Negative Test
	// Negative methods for error messages Boolean for Positive Test

	@Step("Get full name error message (if exists)")
	public String getFullNameErrorMessage() {
		return getTextIfExists(fullNameErrorMsg);
	}

	@Step("Get country error message (if exists)")
	public String getCountryErrorMessage() {
		return getTextIfExists(selectCountryErrorMsg);
	}

	@Step("Get account error message (if exists)")
	public String getAccountErrorMessage() {
		return getTextIfExists(selectAccountErrorMsg);
	}

	@Step("Get email error message (if exists)")
	public String getEmailErrorMessage() {
		return getTextIfExists(emailErrorMsg);
	}

	@Step("Get password error message (if exists)")
	public String getPasswordErrorMessage() {
		return getTextIfExists(passwordErrorMsg);
	}

	@Step("Get confirm password error message (if exists)")
	public String getConfirmPasswordErrorMessage() {
		return getTextIfExists(confirmPasswordErrorMsg);
	}
	
	//Boolean
	
	@Step("Is full name error visible?")
	public boolean isFullNameErrorVisible() {
		 return getFullNameErrorMessage() != null;
	}

	@Step("Is country error visible?")
	public boolean isCountryErrorVisible() {
		 return getCountryErrorMessage() != null;
	}

	@Step("Is account error visible?")
	public boolean isAccountErrorVisible() {
	    return getAccountErrorMessage() != null;
	}

	@Step("Is email error visible?")
	public boolean isEmailErrorVisible() {
	    return getEmailErrorMessage() != null;
	}

	@Step("Is password error visible?")
	public boolean isPasswordErrorVisible() {
	    return getPasswordErrorMessage() != null;
	}

	@Step("Is confirm password error visible?")
	public boolean isConfirmPasswordErrorVisible() {
	    return getConfirmPasswordErrorMessage() != null;
	}
	

	@Step("Verify no validation error messages are visible")
	public boolean noErrorMessagesVisible() {
	    return !isFullNameErrorVisible() &&
	           !isCountryErrorVisible() &&
	           !isAccountErrorVisible() &&
	           !isEmailErrorVisible() &&
	           !isPasswordErrorVisible() &&
	           !isConfirmPasswordErrorVisible();
	}


	// Confirm you are in Registration Form method

	@Step("Is registration page displayed?")
	public boolean isRegistrationPageDisplayed() {
		logger.info("Checking if Registration Page is displayed...");
		return isDisplayed(signUpButton);
	}
	
	//Registration Successful
	@Step("Verify registration is successful (success message visible)")
	public boolean isRegistrationSuccessful() {
	    try {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(12));
			WebElement success = wait.until(ExpectedConditions.visibilityOfElementLocated(registrationSuccessMessage));
	        return success.isDisplayed();
	    } catch (Exception e) {
	        return false; 
	    }
	}


	

}
