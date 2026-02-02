package utils;

import org.openqa.selenium.WebDriver;

public class CommonMethods {
    public static WebDriver driver;

    public void StartBrowser() {

    }

    public void CloseBrowser() {
        if (driver != null) {
            driver.quit();
            //driver = null;
        }
    }
}
