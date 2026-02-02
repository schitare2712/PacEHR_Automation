package utils;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;


public class extentReportManager {
        //Create HTML report 
        private static ExtentReports extent;
    
        public static ExtentReports getReporter() {
            if (extent == null) {
                String date = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
    
                String reportPath = "C:\\Users\\schitare\\source\\PacEHR_Automation_Java\\Reports"
                        + File.separator +date
                        + File.separator +"Report_"+date+"_"+System.currentTimeMillis()+".html";
    
                ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
                extent = new ExtentReports();
                extent.attachReporter(spark);
            }
    
            return extent;
        }
    }
    
    



