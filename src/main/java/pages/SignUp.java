package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.time.Duration;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;


public class SignUp {

    WebDriver driver;

    public SignUp(WebDriver driver) {
        this.driver = driver;
    }

    private By signupLink = By.id("signup");
    private By firstName = By.id("firstName");
    private By lastName = By.id("lastName");
    private By email = By.id("email");
    private By password = By.id("password");
    private By submitButton = By.id("submit");
    private By errorMessage = By.id("error");
    private By addContactButton = By.id("add-contact");

    public void clickSignUp() {
        driver.findElement(signupLink).click();
    }

    public void enterFirstName(String fname) {
        driver.findElement(firstName).sendKeys(fname);
    }

    public void enterLastName(String lname) {
        driver.findElement(lastName).sendKeys(lname);
    }

    public void enterEmail(String mail) {
        driver.findElement(email).sendKeys(mail);
    }

    public void enterPassword(String pwd) {
        driver.findElement(password).sendKeys(pwd);
    }

    public void clickSubmit() {
        driver.findElement(submitButton).click();
    }

    public String getErrorMessage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait
                .until(ExpectedConditions.visibilityOfElementLocated(errorMessage))
                .getText();
    }

    public boolean isAddContactVisible() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement addContact = wait.until(
                ExpectedConditions.visibilityOfElementLocated(addContactButton)
        );
        return addContact.isDisplayed();
    }
    

    // Reusable method
    public void signUp(String fn, String ln, String mail, String pwd) {
        clickSignUp();
        enterFirstName(fn);
        enterLastName(ln);
        enterEmail(mail);
        enterPassword(pwd);
        clickSubmit();
    }
}