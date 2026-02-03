package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import utils.CommonMethods;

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
        //driver.findElement(By.cssSelector("img[src*='get-started-DgXS-Td2.png']")).click();
        driver.findElement(By.cssSelector("header.absolute > div.flex > img.hidden")).click();
        driver.findElement(By.name("email")).sendKeys("christy10ova10@gmail.com");
        driver.findElement(By.name("password")).sendKeys("@Test123456");
        System.out.println("pass1");
    }
    @When("user checks terms and condition")
    public void user_checks_terms_and_condition() {

        driver.findElement(By.name("agreeToTerms")).click();
    }
    @When("clicks on continue")
    public void clicks_on_continue() {
        driver.findElement(By.cssSelector("button[type='submit']")).click();
    }
    @Then("user is successfully logged in")
    public void user_is_successfully_logiged_in() {
        //Validating login with valid credentials
        WebElement dashboard =  driver.findElement(By.xpath("//button[normalize-space()='Dashboard']"));
        Assert.assertTrue(dashboard.isDisplayed());
    }


}
