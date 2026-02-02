package tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import base.baseClass;
import pages.addNewPatient;
import pages.demographics;
import pages.homePage;
import pages.loginPage;
import pages.patientsList;

public class testSuite extends baseClass { 
    WebDriver driver;
    loginPage login_Page;
    homePage home_Page;
    demographics demographics_page;
    patientsList patients;
    addNewPatient newPatient;
    
    @Parameters("environment")
    @Test 
    public void testLogin(String environment){
        login_Page = new loginPage();  
        login_Page.login(environment);
    }
    @Parameters("environment")
    @Test(dependsOnMethods = {"testLogin"})
    public void testPatientList(String environment) {
        patients =  new patientsList();
        patients.patientsMenu(environment);
    }

   // @Test (dependsOnMethods = {"testLogin"})
    public void testHomePage(){
        home_Page = new homePage();
        home_Page.homepage_Validation();
    } 
     // @Test (dependsOnMethods = {"testLogin"})
    public void testNewPatient(){
        newPatient = new addNewPatient();
        newPatient.createPatient();
    }

   // @Test(dependsOnMethods = {"testHomePage"})
    public void testDemographicPage(){
        demographics_page = new demographics();
        demographics_page.demographicMenu();
    }
}
