package com.qabrains.listeners;

import base.Base;
import io.qameta.allure.Allure;
import org.openqa.selenium.*;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.ByteArrayInputStream;

public class AllureEvidenceListener implements ITestListener {

  @Override
  public void onTestFailure(ITestResult result) {
    Object instance = result.getInstance();
    if (!(instance instanceof Base)) return;

    WebDriver driver = ((Base) instance).getDriver();
    if (driver == null) return;

    try {
      byte[] png = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
      Allure.addAttachment("Screenshot", new ByteArrayInputStream(png));
    } catch (Exception ignored) {}

    try {
      Allure.addAttachment("URL", driver.getCurrentUrl());
    } catch (Exception ignored) {}
  }
}
