package utils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;


public class screenshotUtils {

    public static String captureScreenshot(WebDriver driver, String testName) {
        String dateFolder = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
        
        String ssPath="C:\\Users\\schitare\\source\\PacEHR_Automation_Java\\Screenshots"
         + File.separator+ dateFolder
        + File.separator + "screenshot_" + System.currentTimeMillis() + "_" + testName + ".png";


        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File dest = new File(ssPath);
            dest.getParentFile().mkdirs();
            FileHandler.copy(src, new File(ssPath));

        } catch (Exception e) {
            System.out.println("Failed to capture screenshot: " + e.getMessage());
        }

        return ssPath;
    }
}

