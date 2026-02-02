package Listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class retryAnalyzer implements IRetryAnalyzer {
    //This is retry analyzer to run the failed test automatically
    
    private int count = 0;
    private static final int maxTry = 2; // try twice total

    @Override
    public boolean retry(ITestResult result) {
        if (count < maxTry) {
            count++;
            return true;  // re-run this test
        }
        return false;  // mark failed after retries
    }
}


