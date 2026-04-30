package tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LogIn;
import pages.ContactListPage;
import pages.AddContact;

public class SecurityTest extends BaseTest {

    LogIn loginPage;
    ContactListPage contactListPage;
    AddContact addPage;

    @BeforeMethod
    public void setupPages() {

        driver.get("https://thinking-tester-contact-list.herokuapp.com/");

        loginPage = new LogIn(driver);
        contactListPage = new ContactListPage(driver);
        addPage = new AddContact(driver);

        loginPage.enterEmail("terst@gmail.com");
        loginPage.enterPassword("heylil@123");
        loginPage.clickLogin();

        contactListPage.clickAddContact();
    }

//    // Test 1
//    @Test
//    public void verifyFirstNameMoreThan300CharactersShowsError() {
//
//        String longName = "A".repeat(301);
//
//        addPage.enterFirstName(longName);
//        addPage.enterLastName("Brown");
//        addPage.enterPhone("9876543210");
//
//        addPage.clickSubmit();
//
//        String error = addPage.getValidationError();
//
//        Assert.assertTrue(
//                error.length() > 0,
//                "Error message not displayed for first name exceeding 300 characters"
//        );
//    }

     
    @Test
    public void verifyAddressAcceptsEmojisAndNonEnglishCharacters() {

  

        addPage.enterFirstName("Alya");
        addPage.enterLastName("Brown");
        addPage.enterPhone("9876543210");
        addPage.enterStreetAddress1("Apartment 5B");
        addPage.enterStreetAddress2(" cross @#@$:)):");
        addPage.enterCity("Tokyo 日本 😊🏠");
        addPage.enterStateProvince("Tokyo 日本 😊🏠");
        addPage.enterCountry("Japan @#@");

        addPage.clickSubmit();

   
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        
        WebElement addressElement =
        driver.findElement(By.xpath("(//tr[td[text()='Alya Brown']])[1]"));

         String savedAddress = addressElement.getText();

        Assert.assertTrue(savedAddress.contains("日本😊🏠"),
                "Address with non-English characters was not saved");
        



    }


}
