package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BasePage;

public class ContactListPage extends BasePage {

    public ContactListPage(WebDriver driver) {
        super(driver);
    }

    // Locators
    private By addContactBtn = By.id("add-contact");
    private By contactRows = By.xpath("//table/tbody/tr");
    private By logoutBtn = By.id("logout");
    private By contactTable = By.id("myTable");
    private By firstContact = By.xpath("//table/tbody/tr[1]");
    private By deleteBtn = By.id("delete");
   // private By firstContact = By.xpath("(//tr[td[text()='John Smith']])[1]");

    // Actions

    public boolean isAddContactButtonVisible() {
        return driver.findElement(addContactBtn).isDisplayed();
    }
    public boolean isContactListDisplayed() {
        return driver.findElement(contactTable).isDisplayed();
    }
    
    public boolean isContactPresent(String name) {
        return driver.getPageSource().contains(name);
    }
    
    public void clickFirstContact() {
        click(firstContact);
    }

    public void clickAddContact() {
        click(addContactBtn);
    }
    
    public void clickDelete() {
        click(deleteBtn);
        
    }

    public int getContactCount() {
        return driver.findElements(contactRows).size();
    }

    public void clickLogout() {
        click(logoutBtn);
    }

}
