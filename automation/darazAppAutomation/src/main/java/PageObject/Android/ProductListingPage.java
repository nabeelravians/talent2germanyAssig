package PageObject.Android;

import org.openqa.selenium.By;

import static Config.configProperties.appPackageValue;

public class ProductListingPage {
    public static By firstProduct = By.xpath("(//android.widget.FrameLayout[@resource-id=\"com.daraz.android:id/dx_item_content\"])[1]/android.widget.FrameLayout/android.widget.FrameLayout[2]/android.widget.LinearLayout[1]/android.widget.FrameLayout");
}
