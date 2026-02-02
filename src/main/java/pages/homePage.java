package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import base.baseClass;

public class homePage extends baseClass {
    public homePage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath ="//a[@id='Unbilled + Tab']" ) private WebElement unbilled_Tab;
    @FindBy(xpath = "//a[@id='DemographicsTab']") private WebElement demographic_Tab;
    @FindBy(xpath ="//table[contains(@class,'last-child-fix mb-0')]//td[3]") private WebElement encounter_ID;
    @FindBy(xpath = "//div/button[@class='btn-close']") private WebElement close_encounter;

    public void homepage_Validation() {
        click(unbilled_Tab);
        click(demographic_Tab);
        click(encounter_ID);
        click(close_encounter);
    }
}
