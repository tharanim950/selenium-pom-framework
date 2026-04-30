package tests;

	import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
	import org.testng.annotations.BeforeMethod;
	import org.testng.annotations.Test;

	import base.BaseTest;
	import pages.AddContact;
import pages.ContactListPage;
import pages.LogIn;

	public class AddContactTest extends BaseTest {

	    AddContact addPage;

	    @BeforeMethod
	    public void loginAndOpenAddContact() {

	        LogIn login = new LogIn(driver);

	        login.enterEmail("terst@gmail.com");
	        login.enterPassword("heylil@123");
	        login.clickLogin();

	        new WebDriverWait(driver, Duration.ofSeconds(10))
	                .until(ExpectedConditions.urlContains("contactList"));

	        ContactListPage contactPage = new ContactListPage(driver);
	        contactPage.clickAddContact();

	        addPage = new AddContact(driver);
	    
	    }

	    // POSITIVE TEST
	    @Test
	    public void verifyAddContactWithValidDetails() {

	        addPage.enterFirstName("John");
	        addPage.enterLastName("Smith");
	        addPage.enterPhone("1234567890");
	        addPage.enterEmail("john@test.com");

	        addPage.clickSubmit();
	        
	        new WebDriverWait(driver, Duration.ofSeconds(30))
	        .until(ExpectedConditions.urlContains("contactList"));

	        Assert.assertTrue(
	                driver.getCurrentUrl().contains("contactList"),
	                "Contact was not added successfully"
	        );
	    }

	    // NEGATIVE TEST
	    @Test
	    public void verifyAddContactWithMissingRequiredFields() {

	        addPage.enterFirstName("John");
	        // last name missing

	        addPage.clickSubmit();

	        Assert.assertTrue(
	                driver.getCurrentUrl().contains("addContact"),
	                "Form submitted even though required fields were missing"
	        );
	    }
	    
	    @Test
	    public void verifyAddContactWithMissingRequiredFieldsLastName() {

	        addPage.enterLastName("smith");
	        // first name missing

	        addPage.clickSubmit();

	        Assert.assertTrue(
	                driver.getCurrentUrl().contains("addContact"),
	                "Form submitted even though required fields were missing"
	        );
	    }

	    // VALIDATION TEST
	    
	    @Test
	    public void verifyPhoneFieldAcceptsOnlyNumbers() {

	        addPage.enterPhone("abc123");

	        addPage.clickSubmit();

	        String errorMessage = addPage.getValidationError();

	        Assert.assertTrue(
	                errorMessage.contains("Phone"),
	                "Phone validation error message was not displayed"
	        );
	    }
	      
	    // NEGATIVE TEST
	    @Test
	    public void verifyDuplicateContactHandling() {

	        addPage.enterFirstName("John");
	        addPage.enterLastName("Smith");
	        addPage.enterPhone("1234567890");
	        addPage.enterEmail("john@test.com");

	        addPage.clickSubmit();

	        driver.get("https://thinking-tester-contact-list.herokuapp.com/addContact");

	        addPage.enterFirstName("John");
	        addPage.enterLastName("Smith");
	        addPage.enterPhone("1234567890");
	        addPage.enterEmail("john@test.com");

	        addPage.clickSubmit();
	        
	        new WebDriverWait(driver, Duration.ofSeconds(30))
	        .until(ExpectedConditions.urlContains("contactList"));
	        
	        System.out.println(driver.getCurrentUrl());

	        Assert.assertTrue(
	                driver.getCurrentUrl().contains("contactList"),
	                "Application failed when duplicate contact was added"
	        );
	    }

	    // POSITIVE TEST
	    @Test
	    public void verifyFormResetsAfterContactIsAdded() {

	        addPage.enterFirstName("Alice");
	        addPage.enterLastName("Brown");
	        addPage.enterPhone("9876543210");

	        addPage.clickSubmit();

	        driver.get("https://thinking-tester-contact-list.herokuapp.com/addContact");
	        
	        addPage = new AddContact(driver);   // refresh page object

	        Assert.assertTrue(
	                addPage.isFormEmpty(),
	                "Form fields were not reset after contact was added"
	        );
	    }
	

}
