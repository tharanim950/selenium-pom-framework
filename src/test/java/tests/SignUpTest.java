package tests;

import base.BaseTest;
import pages.SignUp;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SignUpTest extends BaseTest {

//    @Test
//    public void verifyValidSignUp() {
//
//        SignUp signUp = new SignUp(driver);
//
//        String dynamicEmail = "userne" + System.currentTimeMillis() + "@mail.com";
//
//        signUp.signUp("Johnn", "Doe", dynamicEmail, "Password123");
//
//        Assert.assertTrue(
//                signUp.isAddContactVisible(),
//                "User was not redirected to Contact List page after signup"
//        );
//    }

//    @Test
//    public void verifyAlreadyRegisteredEmail() {
//
//        SignUp signUp = new SignUp(driver);
//
//        signUp.signUp("Test", "User", "terst@gail.com", "Password123");
//
//        Assert.assertTrue(
//                signUp.getErrorMessage().contains("Email"),
//                "Duplicate email error message not displayed"
//        );
//    }

//    @Test
//    public void verifyBlankFields() {
//
//        SignUp signUp = new SignUp(driver);
//
//        signUp.clickSignUp();
//        signUp.clickSubmit();
//
//        Assert.assertTrue(
//                signUp.getErrorMessage().toLowerCase().contains("required")
//                        || signUp.getErrorMessage().length() > 0,
//                "Validation error not displayed for blank fields"
//        );
//    }
//
    @Test
    public void verifyInvalidEmailFormat() {

        SignUp signUp = new SignUp(driver);

        signUp.signUp("Test", "User", "invalid-email", "Password123");

        String error = signUp.getErrorMessage().toLowerCase();

        Assert.assertTrue(
                error.contains("email") || error.contains("invalid"),
                "Invalid email format validation failed "
        );
    }
}