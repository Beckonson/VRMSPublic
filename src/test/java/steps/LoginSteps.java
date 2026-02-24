package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.LoginPage;
import utils.CommonMethods;
import utils.ConfigReader;

import java.time.Duration;

public class LoginSteps extends CommonMethods {
    //WebDriver driver;


    @Given("User navigate to VRSMS public portal")
    public void user_navigate_to_vrsms_public_portal() {
        StartBrowser();
        /*
        driver = new ChromeDriver();
        driver.get("https://drivers-licences-public-portal-uat.verxid.site/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        */
    }
    @When("user enter valid email and password")
    public void user_enter_valid_email_and_password() {
        //LoginPage login = new LoginPage();

        //WebElement usernamefield = driver.findElement(By.cssSelector("header.absolute > div.flex > img.hidden"));
        //usernamefield.click();
        click(login.usernamefield);

        //WebElement email1 = driver.findElement(By.name("email"));
        //email1.sendKeys("christy10ova10@gmail.com");
        sendText(ConfigReader.read("email"),login.email1);

        //sendText("christy10ova10@gmail.com", loginPage.email1);
        //WebElement password1 = driver.findElement(By.name("password"));
        //password1.sendKeys("@Test123456");
        //sendText("@Test123456", loginPage.password);
        sendText(ConfigReader.read("password"), login.password1);
    }
    @When("user checks terms and condition")
    public void user_checks_terms_and_condition() {
        //LoginPage login = new LoginPage();

        //WebElement terms = driver.findElement(By.name("agreeToTerms"));
        //terms.click();
        click(login.terms);
    }
    @When("clicks on continue")
    public void clicks_on_continue() {
        //LoginPage login = new LoginPage();
        //WebElement contbutton = driver.findElement(By.cssSelector("button[type='submit']"));
        //contbutton.click();
        click(login.contbutton);
        
    }
    @Then("user is successfully logged in")
    public void user_is_successfully_logiged_in() {
        //LoginPage login = new LoginPage();
        //Validating login with valid credentials
        //WebElement dashboard =  driver.findElement(By.xpath("//h3[contains(normalize-space(),'Getting started')]"));
        //WebElement message = driver.findElement(By.xpath("//h3[contains(normalize-space(),'Getting started')]"));
        String successfulLogin = login.message.getText();
        System.out.println(successfulLogin);
        Assert.assertTrue(login.message.isDisplayed());

    }

    @Then("user enters {string} and {string} and verify the {string}")
    public void user_enters_and_and_verify_the(String emailValue, String passwordvalue, String errorMesg) {
        click(login.usernamefield);
        sendText(emailValue, login.email1);
        sendText(passwordvalue, login.password1);
        click(login.terms);
        click(login.contbutton);
        getwait();
        //WebElement errorrMessage = driver.findElement(By.xpath("//div[normalize-space()='Invalid email or password']"));
        String erromessageValue = login.errorMessageLoc.getText();
        System.out.println(erromessageValue);
        Assert.assertEquals(errorMesg, erromessageValue);
    }


}
