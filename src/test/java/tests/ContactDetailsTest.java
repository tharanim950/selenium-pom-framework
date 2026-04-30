package tests;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

import base.BaseTest;
import pages.ContactDetailsPage;
import pages.ContactListPage;
import pages.LogIn;

import java.util.List;

public class ContactDetailsTest extends BaseTest {

    ContactListPage contactPage;
    ContactDetailsPage detailsPage;

    String contactName = "Alice Brown";

    @BeforeMethod
    public void setupPages() {

        driver.get("https://thinking-tester-contact-list.herokuapp.com/");

        LogIn login = new LogIn(driver);

        login.enterEmail("terst@gmail.com");
        login.enterPassword("heylil@123");
        login.clickLogin();

        contactPage = new ContactListPage(driver);

        // click contact from table
        driver.findElement(By.xpath("//tr[td[text()='John Sm']]")).click();

        detailsPage = new ContactDetailsPage(driver);
    }
    
    @Test
    public void verifyDeleteConfirmationAlert() {

        detailsPage.clickDelete();

        Alert alert = driver.switchTo().alert();

        Assert.assertTrue(
                alert.getText().contains("delete"),
                "Delete confirmation alert was not displayed"
        );

        alert.dismiss(); // cancel deletion

    }
    
    @Test
    public void verifyContactCanBeDeleted() {

        detailsPage.clickDelete();

        Alert alert = driver.switchTo().alert();
        alert.accept();
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("contactList"));

        Assert.assertTrue(
                driver.getCurrentUrl().contains("contactList"),
                "User was not redirected to contact list after deleting contact"
        );
    }
    
    
    @Test
    public void verifyContactRemovedAfterRefresh() {

        detailsPage.clickDelete();

        Alert alert = driver.switchTo().alert();
        alert.accept();

        driver.navigate().refresh();

        List<WebElement> contacts =
                driver.findElements(By.xpath("//tr[td[text()='John Sm']]"));

        Assert.assertTrue(
                contacts.size() == 0,
                "Deleted contact still appears in the list after refresh"
        );
    }
}

