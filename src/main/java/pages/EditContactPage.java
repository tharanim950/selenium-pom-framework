package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import base.BasePage;

public class EditContactPage extends BasePage {

    public EditContactPage(WebDriver driver) {
        super(driver);
    }

    private By firstName = By.id("firstName");
    private By lastName = By.id("lastName");
    private By emailField = By.id("email");
    private By phoneField = By.id("phone");
    private By submitBtn = By.id("submit");
    private By cancelBtn = By.id("cancel");
    private By errorMessage = By.id("error");

   
    
    public void updateEmail(String email) {
        clear(emailField);
        type(emailField, email);
    }
    
    public void updatePhone(String ph) {
        clear(phoneField);
        type(phoneField, ph);
    }

    public void clearLastName() {
        clear(lastName);
    }
    
    public void clearEmail() {
        clear(emailField);
    }
    
    public void clearPhone() {
        clear(phoneField);
    }


	public void clickSave() {
        click(submitBtn);
    }

    public void clickCancel() {
        click(cancelBtn);
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }
    public void navigateBack() {
        driver.navigate().back();
    }
}
