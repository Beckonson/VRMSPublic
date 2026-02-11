package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.CommonMethods;

public class PendingPage extends CommonMethods {
    // ===== TEXT FIELDS =====
    @FindBy(name = "vehicleIdentificationNumber")
    public WebElement vinloc;

    // ===== DROPDOWN TRIGGERS (ONLY LABELS) =====
    @FindBy(xpath = "//span[contains(normalize-space(),'Enter Vehicle Category')]")
    public WebElement vehicleCategoryDropdown;

    @FindBy(xpath = "//span[contains(normalize-space(),'Enter Vehicle Type')]")
    public WebElement vehicleTypeDropdown;

    @FindBy(xpath = "//span[contains(normalize-space(),'Select Vehicle Usage Type')]")
    public WebElement vehicleUsageDropdown;

    @FindBy(xpath = "//span[contains(normalize-space(),'Enter Vehicle Make')]")
    public WebElement vehicleMakeDropdown;

    @FindBy(xpath = "//span[contains(normalize-space(),'Enter Vehicle Model')]")
    public WebElement vehicleModelDropdown;

    @FindBy(xpath = "//span[contains(normalize-space(),'Vehicle Body Type')]")
    public WebElement vehicleBodyTypeDropdown;

    @FindBy(xpath = "//span[contains(normalize-space(),'Enter Vehicle Trim')]")
    public WebElement vehicleTrimDropdown;

    // ===== CONSTRUCTOR =====
    public PendingPage() {
        PageFactory.initElements(driver, this);
    }

    // ===== PUBLIC ACTION =====


    // ===== GENERIC DROPDOWN HANDLER =====
    /*
    private void selectFromDropdown(WebElement dropdown, String value) {

        waitForElementToBeClickAble(dropdown);
        dropdown.click();

        By optionLocator =
                By.xpath("//span[normalize-space()='" + value + "']");

        WebElement option = wait.until(
                ExpectedConditions.elementToBeClickable(optionLocator)
        );

        jsScroll(option);
        option.click();

     */
    }


