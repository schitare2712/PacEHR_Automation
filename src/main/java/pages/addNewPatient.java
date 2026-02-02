package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import base.baseClass;
//import utils.configReader;

public class addNewPatient extends baseClass {
    //POM concept for web elements
    @FindBy (xpath = "//a[@title='Add Patient']") private WebElement add_Patient_Button;
    @FindBy (xpath = "//div[text()='Search facility']") private WebElement search_Facility; 
    //select a facility from list
    @FindBy (xpath = "//ng-dropdown-panel[@role='listbox']") private WebElement facility_List; 
    @FindBy (xpath = "//input[@id='firstname']") private WebElement first_Name; 
    @FindBy (xpath = "//input[@id='lastname']") private WebElement last_Name; 
    @FindBy (xpath = "//input[@id='selectdob'])[1]") private WebElement enter_DOB;
    @FindBy (xpath = "//select[@id='selectgender'][@formcontrolname='gender']") private WebElement select_Sex;
    @FindBy (xpath = "//button[id()='nav-address-tab']") private WebElement address_tab; 
    @FindBy (xpath = "//input[@name='postalCode']") private WebElement zip; 
    @FindBy (xpath = "//button[text()='Save']") private WebElement save_Button;

   
    public addNewPatient() {
        PageFactory.initElements(driver, this);
    }

    public void createPatient(){
      click(add_Patient_Button);
      selectByVisibleText(facility_List, " Oak Grove of Shelton ");
      textBox(first_Name, "Smith");
      textBox(last_Name, "Johnson");
      textBox(enter_DOB, "1980-12-27");
      selectByVisibleText(select_Sex, " Male ");
      click(address_tab);
      textBox(zip, "06484");
      click(save_Button);
  
    }


}
