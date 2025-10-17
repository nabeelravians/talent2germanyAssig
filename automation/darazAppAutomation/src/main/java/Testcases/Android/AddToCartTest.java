package Testcases.Android;

import General.GenericFunctions;
import General.baseTest;
import PageObject.Android.*;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.NoSuchElementException;

public class AddToCartTest extends baseTest {
    @Test(priority = 0, description = "verify that user can not checkout without login")
    public static void verifyLoggedInUserCanCheckout(){
        try {
            GenericFunctions.tap(HomePage.searchInputFieald);
            HomePage.searchItem("labubu doll");
            GenericFunctions.tap(HomePage.searchButton);
            GenericFunctions.tap(HomePage.tourSkipButton1);
//            GenericFunctions.tap(HomePage.tourSkipButton2);
            GenericFunctions.tap(ProductListingPage.firstProduct);
            GenericFunctions.tap(ProductDetailPage.buyNowButton);
            GenericFunctions.tap(ProductDetailPage.buyNowButton2);
            Assert.assertTrue(GenericFunctions.isDisplayed(CheckoutPage.checkoutPageTitle));

        } catch (NoSuchElementException e) {
            e.getStackTrace();
        }
    }
}
