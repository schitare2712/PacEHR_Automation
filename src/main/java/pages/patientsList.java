package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import base.baseClass;


public class patientsList extends baseClass {
    //POM concept for web elements
  @FindBy (xpath = "//span[@class='me-2']/a[text()=' Patients ']") private WebElement Patients_menu; 
  @FindBy (xpath = "//table[contains(@class,'table table-hover encounter')]/tbody/tr[1]/td[1]/span") private WebElement Select_Patient; 

    public patientsList() {
        PageFactory.initElements(driver, this);
    }

    public void patientsMenu(String envirnoment){

        click(Patients_menu);
        click(Select_Patient);

     
    }
}

