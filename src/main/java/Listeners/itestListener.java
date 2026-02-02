package Listeners;

import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;
import base.baseClass;
import utils.screenshotUtils;



public class itestListener extends baseClass implements ITestListener {
    
    //These methods created to capture screenshot after execution
    @Override
    public void onTestSuccess(ITestResult result) {
       WebDriver driver= baseClass.getDriver();
        screenshotUtils.captureScreenshot(driver, result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        WebDriver driver= baseClass.getDriver();
        screenshotUtils.captureScreenshot(driver, result.getName());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        screenshotUtils.captureScreenshot(driver, result.getName());
    }
}

    

