package tests;

import base.Base;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest extends Base {

  public BaseTest() { super(null); }

  @BeforeMethod(alwaysRun = true)
  public void setupDriver() {
    driver = chromeDriverConnection();
  }

  @AfterMethod(alwaysRun = true)
  public void tearDown() {
    if (driver != null) driver.quit();
  }
}
