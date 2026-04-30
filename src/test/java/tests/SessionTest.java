package tests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;

import java.time.Duration;
import pages.LogIn;
import pages.AddContact;
import pages.ContactListPage;
import pages.EditContactPage;


public class SessionTest extends BaseTest {

    LogIn loginPage;
    ContactListPage contactListPage;
    AddContact addPage;
    EditContactPage editContactPage;

    @BeforeMethod
    public void setupPages() {

        driver.get("https://thinking-tester-contact-list.herokuapp.com/");

        loginPage = new LogIn(driver);
        contactListPage = new ContactListPage(driver);
        addPage = new AddContact(driver);

        loginPage.enterEmail("terst@gmail.com");
        loginPage.enterPassword("heylil@123");
        loginPage.clickLogin();
        
    }

//    @Test
//    public void verifyLogoutRedirectsToLogin() {
//
//        contactListPage.clickLogout();
//
//        Assert.assertTrue(
//                driver.findElement(By.id("email")).isDisplayed(),
//                "User was not redirected to login page"
//            );
//        
//    }
//
//    @Test
//    public void verifyLoginStatePersistsAfterRefresh() {
//
//        driver.navigate().refresh();
//
//        Assert.assertTrue(
//                driver.getCurrentUrl().contains("contactList"),
//                "User session did not persist after page refresh"
//        );
//    }
//
//    @Test
//    public void verifyLoginRequiredToAccessAddContact() {
//    	
//    	driver.get("https://thinking-tester-contact-list.herokuapp.com/logout");
//    	driver.manage().deleteAllCookies();
//
//        driver.get("https://thinking-tester-contact-list.herokuapp.com/addContact");
//
//        AddContact addPage = new AddContact(driver);
//
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        
//        System.out.println(driver.getCurrentUrl());
//
//        // wait until form loads
//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("firstName")));
//
//        addPage.enterFirstName("Alice");
//        addPage.enterLastName("Brown");
//        addPage.enterPhone("9876543210");
//
//        addPage.clickSubmit();
//
//        String errorMessage = addPage.getValidationError();
//
//        Assert.assertTrue(
//                errorMessage.contains("undefined") || errorMessage.length() > 0,
//                "Error message was not displayed while trying to add contact without logging in"
//        );
//    }
//    

//    
//    @Test
//    public void verifyLoginRequiredToAccessContactList() {
//
//        contactListPage.clickLogout();
//    	driver.manage().deleteAllCookies();
//
//    	   driver.get("https://thinking-tester-contact-list.herokuapp.com/contactList");
//
//    	    List<WebElement> rows = driver.findElements(By.xpath("//table/tbody/tr"));
//
//    	    Assert.assertTrue(rows.isEmpty(),
//    	            "Contacts are visible without login");
//    	}
     
    

//    @Test
//    public void verifyUserCannotGoBackToContactListAfterLogoutUsingBrowserBack() {
//
//        contactListPage.clickLogout();
//
//        driver.navigate().back();
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
//
//        WebElement firstContact = wait.until(
//            ExpectedConditions.visibilityOfElementLocated(By.xpath("//table/tbody/tr[1]"))
//        );
//        
//  ContactListPage contactPage = new ContactListPage(driver);
//        
//        contactListPage.clickFirstContact();
//        
//        editContactPage = new EditContactPage(driver);
//        
//        editContactPage.clearEmail();
//        editContactPage.updateEmail("smithjohn@gmail.com");
//        editContactPage.clickSave();
//        
//        String error = editContactPage.getErrorMessage();
//        
//        Assert.assertTrue(
//                error.contains("undefined"),
//                "Error message was not displayed while trying to edit contact after logging out"
//        );
    @Test
    public void verifyUserCannotGoBackToContactListAfterLogoutUsingBrowserBack() {

        contactListPage.clickLogout();

        driver.navigate().back();

        List<WebElement> rows = driver.findElements(By.xpath("//table/tbody/tr"));

        Assert.assertTrue(rows.isEmpty(),
                "Contacts should not be accessible after logout using browser back");
    
        
    }
}

