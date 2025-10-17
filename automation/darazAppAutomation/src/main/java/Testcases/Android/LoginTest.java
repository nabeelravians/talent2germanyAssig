package Testcases.Android;

import General.GenericFunctions;
import General.baseTest;
import PageObject.Android.HomePage;
import PageObject.Android.LoginPage;
import PageObject.Android.ProductDetailPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.NoSuchElementException;

public class LoginTest extends baseTest {
    @Test(priority = 0, description = "verify the user can login with Google")
    public static void verifyUserCanLoginWithGoogle(){
        try {
            GenericFunctions.tap(HomePage.hpLoginButton);
            GenericFunctions.tap(LoginPage.loginViaGoogle);
            GenericFunctions.tap(LoginPage.policyAgreementYesButton);
            GenericFunctions.tap(LoginPage.firstEmail);
            Assert.assertTrue(GenericFunctions.isDisplayed(HomePage.homePageBanner));
        } catch (NoSuchElementException e) {
            e.getStackTrace();
        }
    }
}
