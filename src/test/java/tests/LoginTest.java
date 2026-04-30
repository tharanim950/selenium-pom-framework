package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.ContactListPage;
import pages.LogIn;

public class LoginTest extends BaseTest {

    LogIn loginPage;

    @BeforeMethod
    public void setupPage() {
        loginPage = new LogIn(driver);
    }

    @Test
    public void testValidLogin() {

        loginPage.enterEmail("terst@gmail.com");
        loginPage.enterPassword("heylil@123");
        loginPage.clickLogin();

        ContactListPage contactPage = new ContactListPage(driver);

boolean isVisible = contactPage.isAddContactButtonVisible();

Assert.assertTrue(
        isVisible,
        "Login failed - Add Contact button not visible"
);
    }

    @Test
    public void testInvalidPassword() {

        loginPage.enterEmail("terst@gmail.com");
        loginPage.enterPassword("WrongPassword");
        loginPage.clickLogin();

        Assert.assertEquals(loginPage.getErrorMessage(),
                "Incorrect username or password");
    }

    @Test
    public void testInvalidEmail() {

        loginPage.enterEmail("wrong@test.com");
        loginPage.enterPassword("heylil@123");
        loginPage.clickLogin();

        Assert.assertEquals(loginPage.getErrorMessage(),
                "Incorrect username or password");
    }

    @Test
    public void testEmptyFields() {

        loginPage.enterEmail("");
        loginPage.enterPassword("");
        loginPage.clickLogin();

        Assert.assertTrue(loginPage.getErrorMessage().length() > 0);
    }

    @Test
    public void testEmptyEmail() {

        loginPage.enterEmail("");
        loginPage.enterPassword("heylil@123");
        loginPage.clickLogin();

        Assert.assertTrue(loginPage.getErrorMessage().length() > 0);
    }

    @Test
    public void testEmptyPassword() {

        loginPage.enterEmail("terst@gmail.com");
        loginPage.enterPassword("");
        loginPage.clickLogin();

        Assert.assertTrue(loginPage.getErrorMessage().length() > 0);
    }

    @Test
    public void testInvalidEmailFormat() {

        loginPage.enterEmail("invalidemail");
        loginPage.enterPassword("heylil@123");
        loginPage.clickLogin();

        Assert.assertTrue(loginPage.getErrorMessage().length() > 0);
    }

    @Test
    public void testPasswordMasking() {

        String fieldType = driver.findElement(By.id("password"))
                .getAttribute("type");

        Assert.assertEquals(fieldType, "password",
        "Password field is not masked");
    }

    @Test
    public void testSQLInjectionAttempt() {

        loginPage.enterEmail("' OR '1'='1");
        loginPage.enterPassword("' OR '1'='1");
        loginPage.clickLogin();

        Assert.assertEquals(
                loginPage.getErrorMessage(),
                "Incorrect username or password",
                "Error message is incorrect"
        );
    }

    @Test
    public void testLeadingTrailingSpaces() {

        loginPage.enterEmail(" terst@gmail.com ");
        loginPage.enterPassword(" heylil@123 ");
        loginPage.clickLogin();

        Assert.assertTrue(driver.getCurrentUrl().contains("contactList")
                || loginPage.getErrorMessage().length() > 0,
        "Login did not succeed and no error message was displayed.");
    }

    @Test
    public void testVeryLongInput() {

        String longEmail = "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa@test.com";
        String longPassword = "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa";

        loginPage.enterEmail(longEmail);
        loginPage.enterPassword(longPassword);
        loginPage.clickLogin();

        Assert.assertTrue(loginPage.getErrorMessage().length() > 0,
        		 "Login did not succeed and no error message was displayed.");
    
    
    }
}
