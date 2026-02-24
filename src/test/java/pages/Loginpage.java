package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.CommonMethods;

public class LoginPage extends CommonMethods {

    @FindBy(css = "header.absolute > div.flex > img.hidden")
    public WebElement usernamefield;

    @FindBy(name = "email")
    public WebElement email1;

    @FindBy(name = "password")
    public WebElement password1;

    @FindBy(name = "agreeToTerms")
    public WebElement terms;

    @FindBy(css = "button[type='submit']")
    public WebElement contbutton;

    @FindBy(xpath = "//h3[contains(normalize-space(),'Getting started')]")
    public WebElement message;

    @FindBy(xpath = "//div[normalize-space()='Invalid email or password']")
    public WebElement errorMessageLoc;

    public LoginPage(){
        PageFactory.initElements(driver,this);
    }



}
