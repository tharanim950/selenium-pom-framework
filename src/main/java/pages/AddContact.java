package pages;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.BasePage;

	public class AddContact extends BasePage {

	    public AddContact(WebDriver driver) {
	        super(driver);
	        PageFactory.initElements(driver, this);
	    }

	    private By firstName = By.id("firstName");
	    private By lastName = By.id("lastName");
	    private By birthdate = By.id("birthdate");
	    private By email = By.id("email");
	    private By phone = By.id("phone");
	    private By strtadd1 = By.id("street1");
	    private By strtadd2 = By.id("street2");
	    private By city = By.id("city");
	    private By province = By.id("stateProvince");
	    private By postalcode = By.id("postalCode");
	    private By country = By.id("country");
	    
	    private By submitBtn = By.id("submit");
	    private By cancelBtn = By.id("cancel");
	    private By logoutBtn = By.id("logout");

	    public void enterFirstName(String fname){
	        type(firstName, fname);
	    }

	    public void enterLastName(String lname){
	        type(lastName, lname);
	    }

	    public void enterBirthDate(String date){
	        type(birthdate, date);
	    }

	    public void enterEmail(String mail){
	        type(email, mail);
	    }

	    public void enterPhone(String ph){
	        type(phone, ph);
	    }
	    
	    public void enterStreetAddress1(String streetadd1){
	        type(strtadd1, streetadd1);
	    }
	    public void enterStreetAddress2(String streetadd2){
	        type(strtadd2, streetadd2);
	    }
	    
	    public void enterCity(String cty){
	        type(city, cty);
	    }
	    
	    public void enterStateProvince(String stprvn){
	        type(province, stprvn);
	    }
	    
	    public void enterPostalCode(String postal){
	        type(postalcode, postal);
	    }

	    public void enterCountry(String coun){
	        type(country, coun);
	    }
	    
	    public void clickSubmit(){
	        click(submitBtn);
	    }
	    
	    public void clickCancel(){
	        click(cancelBtn);
	    }
	    
	    public void clickLogout(){
	        click(logoutBtn);
	        
	    }
	    
	    public void addContact(String fname, String lname, String date,
                String mail, String phoneNumber) {

enterFirstName(fname);
enterLastName(lname);
enterBirthDate(date);
enterEmail(mail);
enterPhone(phoneNumber);

clickSubmit();
}
	    
	    private By validationError = By.id("error");
	    public String getValidationError() {
	        return getText(validationError);
	    }

	    public boolean isFormEmpty() {
	        return driver.findElement(firstName).getAttribute("value").isEmpty();
	    }
	    @FindBy(id = "phone")
	    WebElement ph;
	    
	    public int getPhoneX() {
	        return ph.getLocation().getX();
	    }
	    
	    public int getPhoneY() {
	        return ph.getLocation().getY();
	    }

	    public boolean isPhoneDisplayed() {
	        return ph.isDisplayed();
	    }
	    
	    @FindBy(id = "firstName")
	    WebElement fName;
	    
	    public int getFirstNameX() {
	        return fName.getLocation().getX();
	    }
	    
	    public int getFirstNameY() {
	        return fName.getLocation().getY();
	    }

	    public boolean isFirstNameDisplayed() {
	        return fName.isDisplayed();
	    }
	    
	    @FindBy(id = "lastName")
	    WebElement lName;
	    
	    public int getLastNameX() {
	        return lName.getLocation().getX();
	    }
	    
	    public int getLastNameY() {
	        return lName.getLocation().getY();
	    }

	    public boolean isLastNameDisplayed() {
	        return lName.isDisplayed();
	    }
	    @FindBy(id = "email")
	    WebElement email1;
	    
	    public int getEmailX() {
	        return email1.getLocation().getX();
	    }
	    
	    public int getEmailY() {
	        return email1.getLocation().getY();
	    }

	    public boolean isEmailDisplayed() {
	        return email1.isDisplayed();
	    }
	    @FindBy(id = "birthdate")
	    WebElement dob;
	    
	    @FindBy(id = "street1")
	    WebElement st1;
	    
	    @FindBy(id = "street2")
	    WebElement st2;
	    
	    @FindBy(id = "city")
	    WebElement ct;
	    
	    @FindBy(id = "stateProvince")
	    WebElement sp;
	    
	    @FindBy(id = "postalCode")
	    WebElement pc;
	    
	    @FindBy(id = "country")
	    WebElement coun;
	    
	    @FindBy(id = "submit")
	    WebElement submit;
	    
	    public int getBirthDateY() {
	        return dob.getLocation().getY();
	    }
	   

	    public boolean isSubmitButtonDisplayed() {
	        return submit.isDisplayed();
	    }
	    
	    public int getStreet1Y() {
	        return st1.getLocation().getY();
	    }

	    public int getStreet2Y() {
	        return st2.getLocation().getY();
	    }

	    public int getCityY() {
	        return ct.getLocation().getY();
	    }

	    public int getStateY() {
	        return sp.getLocation().getY();
	    }

	    public int getPostalCodeY() {
	        return pc.getLocation().getY();
	    }

	    public int getCountryY() {
	        return coun.getLocation().getY();
	    }
	    
	    public String getAddressValue1() {
	        return st1.getAttribute("value");
	    }
	    
	    public String getAddressValue2() {
	        return st2.getAttribute("value");
	    }
	    
	    public String getAddressValue3() {
	        return ct.getAttribute("value");
	    }
	    
	    public String getAddressValue4() {
	        return sp.getAttribute("value");
	    }
	    
	    public String getAddressValue5() {
	        return coun.getAttribute("value");
	    }
	    
	  


	    
}
