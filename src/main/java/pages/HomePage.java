package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.Base;

public class HomePage extends Base {

	By userAuthenticationBtn = By.xpath("//span[contains(text(),'User Authentication')]");
	By loginButton = By.xpath("//span[contains(text(),'Login')]");
	By registrationButton = By.xpath("//span[contains(text(),'Registration')]");
	By forgotPasswordButton = By.xpath("//span[contains(text(),'Forgot Password')]");
	By formSubmissionButton = By.xpath("//span[contains(text(),'Form Submission')]");
	By dragAndDropListButton = By.xpath("//span[contains(text(),'Drag and Drop List')]");

	public HomePage(WebDriver driver) {
		super(driver);

	}
	
	public void openUserAuthenticationMenu() {
	    logger.info("Opening User Authentication menu...");
	    click(userAuthenticationBtn);
	}

	public LoginPage goToLoginPage() {
	    logger.info("Navigating to the Login page...");
	    click(loginButton);
	    return new LoginPage(driver);
	}

	public RegistrationPage goToRegistrationPage() {
	    logger.info("Navigating to the Registration page...");

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

	    // Wait for the button to be clickeable
	    WebElement button = wait.until(
	        ExpectedConditions.elementToBeClickable(registrationButton)
	    );

	    button.click();

	    // Wait until the Registration tittle is avielable
	    wait.until(ExpectedConditions.presenceOfElementLocated(
	    	    By.xpath("//*[contains(text(),'Sign') or contains(text(),'Register') or contains(text(),'Account')]")
	    	));



	 

	    logger.info("Registration page loaded successfully.");
	    return new RegistrationPage(driver);
	}


	public ForgotPasswordPage goToForgotPasswordPage() {
	    logger.info("Navigating to the Forgot Password page...");
	    click(forgotPasswordButton);
	    return new ForgotPasswordPage(driver);
	}

	public FormSubmissionPage goToFormSubmissionPage() {
	    logger.info("Navigating to the Form Submission page...");
	    click(formSubmissionButton);
	    return new FormSubmissionPage(driver);
	}

	public DragAndDropListPage goToDragAndDropPage() {
	    logger.info("Navigating to the Drag and Drop page...");
	    click(dragAndDropListButton);
	    return new DragAndDropListPage(driver);
	}

}
