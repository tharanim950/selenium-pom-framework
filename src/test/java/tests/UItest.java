package tests;

	import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
	import org.testng.annotations.BeforeMethod;
	import org.testng.annotations.Test;

	import base.BaseTest;
	import pages.LogIn;
	import pages.AddContact;
import pages.ContactDetailsPage;
import pages.ContactListPage;

	public class UItest extends BaseTest {

	    LogIn loginPage;
	    AddContact addPage;
	    ContactListPage contactListPage;
	    ContactDetailsPage detailsPage;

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
	    
//	    @Test
//	    public void verifyAddContactFormFieldsVisible() {
//
//	        contactListPage.clickAddContact();
//
//	        Assert.assertTrue(addPage.isFirstNameDisplayed());
//	        Assert.assertTrue(addPage.isLastNameDisplayed());
//	        Assert.assertTrue(addPage.isEmailDisplayed());
//	        Assert.assertTrue(addPage.isPhoneDisplayed());
//	        Assert.assertTrue(addPage.isSubmitButtonDisplayed());
//	    }
	    
//	    @Test
//	    public void verifyAddContactFormFieldsAligned() {
//
//	        contactListPage.clickAddContact();
//
//	        int firstNameY = addPage.getFirstNameY();
//	        int lastNameY = addPage.getLastNameY();
//	        int dobY = addPage.getBirthDateY();
//	        int emailY = addPage.getEmailY();
//	        int phoneY = addPage.getPhoneY();
//	        int street1Y = addPage.getStreet1Y();
//	        int street2Y = addPage.getStreet2Y();
//	        int cityY = addPage.getCityY();
//	        int stateY = addPage.getStateY();
//	        int postalCodeY = addPage.getPostalCodeY();
//	        int countryY = addPage.getCountryY();
//
//
//	        // Same row validations
//
//	        Assert.assertEquals(firstNameY, lastNameY, "First Name and Last Name should be on same row");
//
//	        Assert.assertEquals(emailY, phoneY, "Email and Phone should be on same row");
//
//	        Assert.assertEquals(cityY, stateY, "City and State should be on same row");
//
//	        Assert.assertEquals(postalCodeY, countryY, "Postal Code and Country should be on same row");
//
//
//	        // Vertical order validations
//
//	        Assert.assertTrue(dobY > firstNameY, "DOB should appear below First Name");
//
//	        Assert.assertTrue(emailY > dobY, "Email should appear below DOB");
//
//	        Assert.assertTrue(street1Y > emailY, "Street Address 1 should appear below Email");
//
//	        Assert.assertTrue(street2Y > street1Y, "Street Address 2 should appear below Street Address 1");
//
//	        Assert.assertTrue(cityY > street2Y, "City should appear below Street Address 2");
//
//	        Assert.assertTrue(postalCodeY > cityY, "Postal Code should appear below City");
//	    }
//	    
	    @Test
	    public void verifyConfirmationAfterAddingContact() {

	        contactListPage.clickAddContact();

	        addPage.enterFirstName("Alice");
	        addPage.enterLastName("Brown");
	        addPage.enterEmail("alicebrown@gmail.com");
	        addPage.enterPhone("9876543210");

	        addPage.clickSubmit();
	        
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        
	        List<WebElement> contacts =
	                driver.findElements(By.xpath("//tr[td[text()='Alice']]"));
	                

	        Assert.assertTrue(
	                contacts.size() > 0,
	                "Contact was not added successfully");
	    }
//	    
	    @Test
	    public void verifyConfirmationAfterDeletingContact() {

	    	driver.findElement(By.xpath("//tr[td[text()='Alice Brown']]")).click();

	       // contactListPage.clickDelete();
	    	detailsPage = new ContactDetailsPage(driver);
	        detailsPage.clickDelete();

	        Alert alert = driver.switchTo().alert();
	        alert.accept();
	        
           WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        
	       

	        List<WebElement> contacts =
	                driver.findElements(By.xpath("//tr[td[text()='Alice Brown']]"));

	        Assert.assertTrue(
	                contacts.size() == 0,
	                "Deleted contact still appears in the list after refresh"
	        );
	    }
	    


	
}
