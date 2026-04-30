package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.ContactListPage;
import pages.LogIn;

public class ContactListTest extends BaseTest {

    private void login() {
        LogIn loginPage = new LogIn(driver);
        loginPage.enterEmail("terst@gmail.com");
        loginPage.enterPassword("heylil@123");
        loginPage.clickLogin();
    }

    @Test
    public void verifyAddContactButtonVisible() {

        login();   // login required

        ContactListPage contactPage = new ContactListPage(driver);

        boolean isVisible = contactPage.isAddContactButtonVisible();

        Assert.assertTrue(isVisible, "Add Contact button is not visible");
    }

    @Test
    public void verifyUserCanClickAddContact() {

        login();   // login required

        ContactListPage contactPage = new ContactListPage(driver);

        contactPage.clickAddContact();

        String currentUrl = driver.getCurrentUrl();

        Assert.assertTrue(currentUrl.contains("addContact"),
                "User was not navigated to Add Contact page");
    }

    @Test
    public void verifyContactPageCannotBeAccessedWithoutLogin() {
    	driver.manage().deleteAllCookies();

        driver.get("https://thinking-tester-contact-list.herokuapp.com/contactList");

        Assert.assertTrue(
                driver.getCurrentUrl().contains("contactList"),
                "Contact List page was not accessible directly"
        );
    }
}