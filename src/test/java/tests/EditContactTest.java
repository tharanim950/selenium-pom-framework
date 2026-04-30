package tests;
	import org.testng.Assert;
	import org.testng.annotations.BeforeMethod;
	import org.testng.annotations.Test;

	import base.BaseTest;
	import pages.LogIn;
	import pages.ContactListPage;
	import pages.ContactDetailsPage;
	import pages.EditContactPage;

	public class EditContactTest extends BaseTest {

	    LogIn loginPage;
	    ContactListPage contactListPage;
	    ContactDetailsPage contactDetailsPage;
	    EditContactPage editContactPage;

	    @BeforeMethod
	    public void setupPages() {

	        loginPage = new LogIn(driver);
	        contactListPage = new ContactListPage(driver);
	        contactDetailsPage = new ContactDetailsPage(driver);
	        editContactPage = new EditContactPage(driver);

	        // Login
	        loginPage.enterEmail("terst@gmail.com");
	        loginPage.enterPassword("heylil@123");
	        loginPage.clickSubmit();

	        // Open a contact
	        contactListPage.clickFirstContact();

	        // Go to edit page
	        contactDetailsPage.clickEdit();
	    }
	    
	    @Test
	    public void verifyContactCanBeEditedSuccessfully() {

	        editContactPage.clearEmail();
	        editContactPage.updateEmail("smithjohn@gmail.com");
	        
	        editContactPage.clearPhone();
	        editContactPage.updatePhone("9876543210");

	        editContactPage.clickSave();

	        Assert.assertTrue(driver.getCurrentUrl().contains("contactDetails"));
	    }
//	    
//	    @Test
//	    public void verifyCancelEditDoesNotSaveChanges() {
//
//	    	editContactPage.clearEmail();
//	        editContactPage.updateEmail("sjohn@gmail.com");
//
//	        editContactPage.clickCancel();
//
//	        Assert.assertTrue(driver.getCurrentUrl().contains("contactDetails"));
//	    }
//	    
//	    @Test
//	    public void verifyBackNavigationDoesNotSaveChanges() {
//
//	    	editContactPage.clearEmail();
//	        editContactPage.updateEmail("sjohn@gmail.com");
//
//	        editContactPage.navigateBack();
//
//	        Assert.assertTrue(driver.getCurrentUrl().contains("contactDetails"));
//	    }
//	    
	    @Test
	    public void verifyErrorWhenLastNameRemoved() {

	        editContactPage.clearLastName();
	        editContactPage.clickSave();

	        String error = editContactPage.getErrorMessage();

	        Assert.assertTrue(error.contains("lastName"));
	    }

}
