package Listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import utils.extentReportManager;

public class extentReport implements ITestListener {
    // Create test result as pass and failed to create report
    private static ExtentReports extent = extentReportManager.getReporter();
    //This is to separete tests of parallel testing to avoid mixed result
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    // Create a new entry in the report for every test method that begins execution.
    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName());
        test.set(extentTest);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.get().pass("Test Passed");
    }
    // Log failure details, including stack trace (Throwable).
    @Override
    public void onTestFailure(ITestResult result) {
        test.get().fail(result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        test.get().skip("Test Skipped");
    }

    // Flush writes all the accumulated test data to the report file.
    @Override
    public void onFinish(ITestContext context) {
        extent.flush();          
    }
}
