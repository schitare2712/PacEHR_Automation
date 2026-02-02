package base;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import utils.browserFactory;
import utils.configReader;

public class baseClass {
    protected static WebDriver driver;
    protected static WebDriverWait wait;


    //Initiallise browser and open URL after passing the browser and envirnoment
    @Parameters({ "browser", "environment" })
    @BeforeSuite
    public void setUpSuite(String browser,String environmentName) {
        System.out.println(browser+" "+environmentName);
        driver = browserFactory.startBrowser(browser);
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        // create object of config reader to fetch the base url as per envirnoment
       configReader ConfigReader = new configReader();  
       String baseUrl =ConfigReader.getBaseUrl(environmentName);
       driver.get(baseUrl);
    }
    //tear down the browser after all execution
    @AfterSuite
    public void tearDownSuite() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    //create static driver method for iTest Listener for screenshot on every method
    public static WebDriver getDriver() {
        return driver;
    }
    // ---------- Common wait & action helpers ----------

    protected WebElement waitForVisibility(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    protected WebElement waitForClickable(WebElement element){
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    protected void textBox(WebElement element, String text2) {
        waitForAnyLoader();
        waitForVisibility(element);
        element.clear();
        element.sendKeys(text2);
    }

    protected void click(WebElement element) {
        waitForAnyLoader();
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();
    }

    public void selectByVisibleText(WebElement element, String text) {
        waitForAnyLoader();
        Select select = new Select(waitForClickable(element));
        select.selectByVisibleText(text);
    }

    public void selectByIndex(WebElement element, int index) {
        waitForAnyLoader();
        Select select = new Select(waitForClickable(element));
        select.selectByIndex(index);
    }

    protected void selectByValue(WebElement element, String value) {
        waitForAnyLoader();
        Select select = new Select(waitForClickable(element));
        select.selectByValue(value);
    }

    public void waitForAnyLoader() {
    // 1. First check if any loader is present in the DOM
    List<WebElement> loaders = driver.findElements(By.xpath("//div[@class='spinner-border c-common']"));

    // If no loader element exists on this screen, just return
    if (loaders.isEmpty()) {
        return;
    }
    // 2. If loaders exist, wait until all of them become invisible
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    wait.until(ExpectedConditions.invisibilityOfAllElements(loaders));
    }

}






