package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import base.BasePage;

public class ContactDetailsPage extends BasePage {

    public ContactDetailsPage(WebDriver driver) {
        super(driver);
    }

    private By editBtn = By.id("edit-contact");
    private By deleteBtn = By.id("delete");
   

    public void clickEdit() {
        click(editBtn);
        
    }
    
    public void clickDelete() {
        click(deleteBtn);
        
    }

    
}
