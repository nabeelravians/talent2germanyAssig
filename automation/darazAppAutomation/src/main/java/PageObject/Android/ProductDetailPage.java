package PageObject.Android;

import org.openqa.selenium.By;

import static Config.configProperties.appPackageValue;

public class ProductDetailPage {

    public static By buyNowButton=By.id(appPackageValue+":id/other_action_container_action");
    public static By buyNowButton2=By.id(appPackageValue+":id/actions_container");
    public static By tutorialPopup = By.id(appPackageValue+":id/dialog_title");

}
