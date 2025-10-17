package PageObject.Android;

import General.GenericFunctions;
import org.openqa.selenium.By;
import org.testng.Assert;

import static Config.configProperties.appPackageValue;
import static General.webDriverFactory.driver;

public class HomePage {
    public static By homePageLogin=By.id(appPackageValue+":id/hp_login_button");
    public static By searchInputFieald=By.id(appPackageValue+":id/textSwitcher");
    public static By searchInputBox = By.id(appPackageValue+":id/search_input_box");
    public static By homePageBanner=By.id(appPackageValue+":id/iv_homepage_banner");
    public static By searchButton = By.id(appPackageValue+":id/search_button");
    public static By hpLoginButton = By.id(appPackageValue+":id/hp_login_button");
    public static By account = By.xpath("//*[@text='Account']");
    public static By settingGearIcon = By.xpath("//androidx.recyclerview.widget.RecyclerView/android.widget.FrameLayout[1]//android.widget.ImageView[2]");
    public static By tourSkipButton1 = By.id(appPackageValue+":id/tv_topfilter_skip");
    public static By tourSkipButton2 = By.id(appPackageValue+":id/tv_funnel_filter_skip");

    public static void verifySearchButtonAppear()
    {
        Assert.assertTrue(GenericFunctions.isDisplayed(searchInputFieald));
    }
    public static void verifyLoginBannerAppear()
    {
        Assert.assertTrue(GenericFunctions.isDisplayed(homePageLogin));
    }
    public static  void verifyHomePageBannerAppear()
    {
        Assert.assertTrue(GenericFunctions.isDisplayed(homePageBanner));
    }

    public static void tapOnAccount()
    {
        GenericFunctions.tap(account);
    }
    public static void tapOnSettingGearIcon()
    {
        GenericFunctions.tap(settingGearIcon);
    }
    public static  void searchItem(String itemName)
    {
        driver.findElement(searchInputBox).sendKeys(itemName);
    }

}
