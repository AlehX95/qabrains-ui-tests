package base;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;
import java.util.Collections;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.StaleElementReferenceException;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;

public class Base {
	protected WebDriver driver;
	protected WebDriverWait wait;
	protected static final Logger logger = LogManager.getLogger(Base.class);

	public Base(WebDriver driver) {
		  this.driver = driver;
		  if (driver != null) {
		    this.wait = new WebDriverWait(driver, Duration.ofSeconds(3));
		  }
		}

		public WebDriver getDriver() {
		  return driver;
		}


	public WebDriver chromeDriverConnection() {
		logger.info("Initializing ChromeDriver");
		try {
			// Setup ChromeDriver using WebDriverManager
			WebDriverManager.chromedriver().setup();

			// Launch Chrome browser
			driver = new ChromeDriver();
			logger.info("Chrome browser launched successfully.");

			// Maximize window
			driver.manage().window().maximize();

			// Define explicit wait
			wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			logger.info("WebDriverWait initialized successfully.");
		} catch (Exception e) {
			logger.error("Error initializing ChromeDriver: " + e.getMessage());
		}

		return driver;

	}

	public WebElement findElement(By locator) {
		try {
			logger.info("Waiting for element: " + locator);
			return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		} catch (Exception e) {
			logger.error("Unable to find element: " + locator + " - " + e.getMessage());
			return null;
		}
	}

	public List<WebElement> findElements(By locator) {
		try {
			logger.info("Waiting for elements: " + locator);
			return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
		} catch (Exception e) {
			logger.error("Unable to find elements: " + locator + " - " + e.getMessage());

			return Collections.emptyList();
		}

	}

	public void visit(String url) {
		try {
			logger.info("Navigating to: " + url);
			driver.get(url);
			logger.info("Page loaded successfully: " + url);
		} catch (Exception e) {
			logger.error("Failed to navigate to: " + url + " - " + e.getMessage());

		}

	}

	public void click(By locator) {
		try {
			logger.info("Attempting to click element: " + locator);

			// Automatic scroll before the interact
			WebElement element = findElement(locator);
			if (element == null) {
				logger.error("Cannot click element because it was not found: " + locator);
				return;
			}

			((JavascriptExecutor) driver)
					.executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", element);

			Thread.sleep(200);

			logger.info("Scrolled element into view: " + locator);

			// Explicit wait to be clickable
			WebElement clickable = wait.until(ExpectedConditions.elementToBeClickable(locator));

			// Real click
			clickable.click();
			logger.info("Clicked element successfully: " + locator);

		} catch (Exception e) {
			logger.error("Failed to click element: " + locator + " - " + e.getMessage());
		}
	}

	public void type(By locator, String text) {
	    try {
	        logger.info("Typing text into element: " + locator + " Value: " + text);

	        // Re-locate fresh element
	        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));

	        // Ensure visible before scrolling
	        wait.until(ExpectedConditions.visibilityOf(element));

	        // Gentle scroll AFTER visibility
	        ((JavascriptExecutor) driver)
	                .executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element);

	        // Wait again after scroll for DOM stability
	        element = wait.until(ExpectedConditions.elementToBeClickable(locator));

	        element.clear();
	        element.sendKeys(text);

	        logger.info("Text typed successfully into element: " + locator);

	    } catch (StaleElementReferenceException e) {
	        logger.warn("Stale element detected, retrying: " + locator);

	        try {
	            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
	            element.clear();
	            element.sendKeys(text);
	        } catch (Exception ex) {
	            logger.error("Failed after stale retry: " + locator + " - " + ex.getMessage());
	        }

	    } catch (Exception e) {
	        logger.error("Failed to type text into element: " + locator + " - " + e.getMessage());
	    }
	}


	public String getText(By locator) {
		try {
			logger.info("Getting text from element: " + locator);
			WebElement element = findElement(locator);
			if (element != null) {
				String text = element.getText().trim();
				logger.info("Text retrieved from element: '" + text + "'");
				return text;
			} else {
				logger.warn("Element not found, unable to get text: " + locator);
				return null;
			}
		} catch (Exception e) {
			logger.error("Failed to get text from element: " + locator + " - " + e.getMessage());
			return null;
		}
	}

	public String getTextIfExists(By locator) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(1));
			WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
			return element.getText();
		} catch (Exception e) {
			return null;
		}
	}

	public boolean isDisplayedSafe(By locator) {
		WebElement element = findElementSafe(locator);
		return element != null && element.isDisplayed();
	}

	public WebElement findElementSafe(By locator) {
		try {
			return driver.findElement(locator);
		} catch (NoSuchElementException e) {
			return null; // doesnt exist and is not valid
		}
	}

	public boolean isDisplayed(By locator) {
		try {
			logger.info("Checking if element is displayed: " + locator);
			WebElement element = findElement(locator);
			if (element != null && element.isDisplayed()) {
				logger.info("Element is displayed: " + locator);
				return true;
			} else {
				logger.warn("Element is not displayed or not found: " + locator);
				return false;
			}

		} catch (Exception e) {
			logger.error("Error checking if element is displayed: " + locator + " - " + e.getMessage());
		}
		return false;

	}

	public String getAttribute(By locator, String attribute) {
		try {
			logger.info("Getting attribute '" + attribute + "' from element: " + locator);
			WebElement element = findElement(locator);
			if (element != null) {
				String value = element.getAttribute(attribute);
				logger.info("Attribute '" + attribute + "' value: '" + value + "'");
				return value;
			} else {
				logger.warn("Element not found, unable to get attribute: " + locator);
				return null;
			}
		} catch (Exception e) {
			logger.error(
					"Failed to get attribute '" + attribute + "' from element: " + locator + " - " + e.getMessage());
		}
		return null;
	}

	public WebElement waitElementToBeVisible(By locator) {
		try {
			logger.info("Waiting for element to be visible: " + locator);
			WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
			logger.info("Element is visible: " + locator);
			return element;
		} catch (Exception e) {
			logger.error("Element not visible: " + locator + " - " + e.getMessage());
			return null;
		}
	}

	public WebElement waitElementToBeClickable(By locator) {
		try {
			logger.info("Waiting for element to be clickable: " + locator);
			WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
			logger.info("Element is clickable: " + locator);
			return element;
		} catch (Exception e) {
			logger.error("Element not clickable: " + locator + " - " + e.getMessage());
			return null;
		}

	}

	public WebElement waitForPresence(By locator) {
		try {
			logger.info("Waiting for presence of element in the DOM: " + locator);
			WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
			logger.info("Element is present in the DOM: " + locator);
			return element;
		} catch (Exception e) {
			logger.error("Element not present in the DOM: " + locator + " - " + e.getMessage());
			return null;
		}
	}

	public void scrollToElement(By locator) {
		try {
			logger.info("Scrolling to element: " + locator);
			WebElement element = findElement(locator);
			if (element != null) {
				// Call Javascript and send element to arguments[0]
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
				logger.info("Scrolled to element successfully: " + locator);
			} else {
				logger.warn("Element not found, scroll skipped: " + locator);
			}
		} catch (Exception e) {
			logger.error("Failed to scroll to element: " + locator + " - " + e.getMessage());
		}
	}

	public void hoverOverElement(By locator) {
		try {
			logger.info("Hovering over element: " + locator);
			WebElement element = findElement(locator);
			if (element != null) {
				// Call Actions to have more dynamic actions
				Actions actions = new Actions(driver);
				actions.moveToElement(element).perform();
				logger.info("Mouse hovered successfully over element: " + locator);
			} else {
				logger.warn("Element not found, hover skipped: " + locator);
			}
		} catch (Exception e) {
			logger.error("Failed to hover over element: " + locator + " - " + e.getMessage());
		}
	}

	public void quit() {
		try {
			logger.info("Closing browser and ending WebDriver session...");
			if (driver != null) {
				driver.quit();
				logger.info("Browser closed and WebDriver session ended successfully.");
			} else {
				logger.warn("Driver is null, no browser to close.");
			}
		} catch (Exception e) {
			logger.error("Failed to close browser: " + e.getMessage());
		}
	}

	public String takeScreenshot(String testName) {
		try {
			// Date to avoid duplicates
			String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
			String fileName = testName + "_" + timestamp + ".png";

			// folders of the screenshots
			String filePath = System.getProperty("user.dir") + "/screenshots/" + fileName;

			// Take screenshot
			TakesScreenshot ts = (TakesScreenshot) driver;
			File source = ts.getScreenshotAs(OutputType.FILE);
			File destination = new File(filePath);

			// Save the file
			FileUtils.copyFile(source, destination);

			logger.info("Screenshot saved: " + filePath);
			return filePath;

		} catch (Exception e) {
			logger.error("Failed to capture screenshot: " + e.getMessage());
			return null;
		}
	}

}