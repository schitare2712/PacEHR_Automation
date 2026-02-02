package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import base.baseClass;

public class demographics extends baseClass {
    //POM concept for web elements
    @FindBy (xpath = "//li[@data-bs-target='#Demographics-collapse']//button") private WebElement demographic_menu;
    @FindBy (xpath = "//button[@aria-controls='dashboard']/span[text()='Explore Patients']") private WebElement explore_Patient_menu; 
    
    public demographics() {
        PageFactory.initElements(driver, this);
    }


    public void demographicMenu(){
        click(demographic_menu);
        click(explore_Patient_menu);
    }


}
