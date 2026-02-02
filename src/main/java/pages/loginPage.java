package pages;
import base.baseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.configReader;

public class loginPage extends baseClass {


    @FindBy(xpath = "//div/input[@name='email']") private WebElement userName;
    @FindBy(xpath="//div/input[@name='pass']") private WebElement passWord;
    @FindBy(xpath ="//div//button[@type='submit']") private WebElement loginBtn;
    @FindBy (xpath ="//select[@id='account']") private WebElement accDrop;
    @FindBy (xpath = "//button[@class=\"btn btn-common\" and @type=\"button\"]") private WebElement cont_button;

    public loginPage() {
        PageFactory.initElements(driver, this);  // Read the elements by using the page factory
    }

   public void login(String envirnoment) {       
        configReader ConfigReader=new configReader();
        String user = ConfigReader.getUsername(envirnoment); 
        String pass = ConfigReader.getPassword(envirnoment); 
        textBox(userName, user);
        textBox(passWord, pass);
        click(loginBtn);
     

        
    }
    }

    

