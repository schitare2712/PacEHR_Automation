package pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import base.baseClass;
//import utils.configReader;
import utils.configReader;

public class encounterPage extends baseClass {

@FindBy (xpath = "//button[@title='Edit Patient']/preceding-sibling::button[@title='Add Encounter']") private WebElement add_Encounter_Button;
@FindBy (xpath = "//select[@id='selectType']") private WebElement select_Visit_Type;
@FindBy (xpath = "//button[text()='Create Encounter']") private WebElement create_encounter_Button;
@FindBy (xpath = "//h5[text()='Encounter exists for same DOS']") private WebElement encounter_Exists_Popup;
@FindBy (xpath = "//button[text()='Skip']") private WebElement skip_Button;
@FindBy (xpath = "//a[text()='Problem List'])[1]") private WebElement problem_List_Tab;
@FindBy (xpath = "//input[@id='icdInput']") private WebElement icd_Textbox;
@FindBy (xpath = "//input[@id='cptInput']") private WebElement cpt_Textbox;
@FindBy (xpath = "//span[text()='Unspecified urinary incontinence']/preceding::a[@title='add to patient and encounter diagnosis']") private WebElement add_Icd_Plus_Button;
@FindBy (xpath = "//a[@title='add to encounter CPT'][text()='C1131']") private WebElement add_CPT_Plus_Button;
@FindBy (xpath = "//button[text()='Sign and Close Encounter']") private WebElement sign_And_Close_Button;
@FindBy (xpath = "//input[@id='patient-det-tab']") private WebElement encounter_Details_Tab;
@FindBy(xpath = "//button[title()='Delete Encounter']")private WebElement delete_Encounter_Btn;
@FindBy(xpath=  "//div/input[@name='conPassword']") private WebElement confirmPassWord;
@FindBy (xpath = "//button[text()='Continue']") private WebElement continue_Button;
@FindBy(xpath = "//button[title()='Edit Patient']")private WebElement edit_Encounter_Btn;
public encounterPage() {
        PageFactory.initElements(driver, this);  // Read the elements by using the page factory
    }

   public void createEncounter(String envirnoment) {       
        click(add_Encounter_Button);
        if(encounter_Exists_Popup.isDisplayed()) {
            click(skip_Button);
        }else
            click(create_encounter_Button);
        selectByVisibleText(select_Visit_Type,"NF");
        click(create_encounter_Button);
        click(problem_List_Tab);
        textBox(icd_Textbox, "C12");
        icd_Textbox.sendKeys(Keys.ENTER);
        click(add_Icd_Plus_Button);
        textBox(cpt_Textbox, "C2200");
        cpt_Textbox.sendKeys(Keys.ENTER);
        click(add_CPT_Plus_Button);
        //click(sign_And_Close_Button);
        click(encounter_Details_Tab);
        click(delete_Encounter_Btn);

        //Delete created encounter by entering password saved in config properties file
        configReader ConfigReader2=new configReader();
        String pass2 = ConfigReader2.getPassword(envirnoment); 
        textBox(confirmPassWord, pass2);
        click(continue_Button);

        //validation**
        if(edit_Encounter_Btn.isDisplayed()) {
            throw new RuntimeException("Encounter Deleted Sucessfully");
        }

}
}