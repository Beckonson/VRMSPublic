package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.CommonMethods;

public class proceedRegPage extends CommonMethods {
    @FindBy(name = "vehicleIdentificationNumber")
    public WebElement vinloc;

    @FindBy(xpath = "//span[contains(normalize-space(),'Enter Vehicle Category')]")
    public WebElement VehlCatloc;
    @FindBy(xpath = "//span[contains(normalize-space(),'private')]")
    public WebElement veklsel;

    @FindBy(xpath = "//span[contains(normalize-space(),'Enter Vehicle Type')]")
    public WebElement typ;
    @FindBy(xpath = "//span[contains(normalize-space(),'bus')]")
    public WebElement Selvehcl;

    @FindBy(xpath = "//span[contains(normalize-space(),'Select Vehicle Usage Type')]")
    public WebElement vehUsTyp;
    @FindBy(xpath = "//span[contains(normalize-space(),'commercial')]")
    public WebElement selvhUsTyp;

    @FindBy(xpath = "//span[contains(normalize-space(),'Enter Vehicle Make')]")
    public WebElement vehmake;
    @FindBy(xpath = "//span[contains(normalize-space(),'Acura')]")
    public WebElement selvehmak;

    @FindBy(xpath = "//span[contains(normalize-space(),'Enter Vehicle Model')]")
    public WebElement vmodl;
    @FindBy(xpath = "//span[contains(normalize-space(),'MDX')]")
    public WebElement selVmodln;

    @FindBy(xpath = "//span[contains(normalize-space(),'Vehicle Body Type')]")
    public WebElement vehBtyp;
    @FindBy(xpath = "//span[normalize-space()='SUV']")
    public WebElement selvehbtyp;

    @FindBy(xpath = "//span[contains(normalize-space(),'Enter Vehicle Trim')]")
    public WebElement vehclTrm;
    @FindBy(xpath = "//span[normalize-space()='4dr SUV (3.5L 6cyl 6A)']")
    public WebElement selVehclTrm;



public proceedRegPage(){
    PageFactory.initElements(driver,this);
}

}
