package pages;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import base.BasePage;

	public class LogIn extends BasePage {

	    public LogIn(WebDriver driver) {
	        super(driver);
	    }

	    private By email = By.id("email");
	    private By password = By.id("password");
	    private By submitBtn = By.id("submit");
	    private By signUpLink = By.id("signup");
	    private By errorMessage = By.id("error");

	    public void enterEmail(String mail) {
	        type(email, mail);
	    }

	    public void enterPassword(String pass) {
	        type(password, pass);
	    }

	    public void clickLogin() {
	        click(submitBtn);
	    }

	    public void clickSignUp() {
	        click(signUpLink);
	    }

	    public String getErrorMessage() {
	        return getText(errorMessage);
	    }
	    public void clickSubmit() {
	        driver.findElement(submitBtn).click();
	    }
	

}
