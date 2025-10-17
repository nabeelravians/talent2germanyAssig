package PageObject.Android;

import General.GenericFunctions;
import org.openqa.selenium.By;
import org.testng.Assert;

import static Config.configProperties.appPackageValue;
import static General.webDriverFactory.driver;

public class LoginPage {
    public static By loginLandingPage=By.id(appPackageValue+":id/laz_login_landing_top_banner");
    public static By loginViaGoogle = By.id(appPackageValue+":id/laz_third_login_google_tips");
    public static By firstEmail = By.xpath("(//android.widget.LinearLayout[@resource-id=\"com.google.android.gms:id/container\"])[1]/android.widget.LinearLayout");
    public static By policyAgreementYesButton = By.id(appPackageValue+":id/tv_agree");
}
