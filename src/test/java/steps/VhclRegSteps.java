package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import utils.CommonMethods;

public class VhclRegSteps extends CommonMethods {
    @Given("user is on VRMS to register a new vehicle")
    public void user_is_on_vrms_to_register_a_new_vehicle() {
        driver.findElement(By.xpath("//button[normalize-space()='Register Vehicle']")).click();
        driver.findElement(By.xpath("//button[normalize-space()='New Vehicle']")).click();
        WebElement vehicle = driver.findElement(By.xpath("//button[normalize-space()='My Vehicles']"));
        String MyVehicle = vehicle.getText();
        System.out.println(MyVehicle);
        vehicle.click();

        driver.findElement(By.xpath("//button[normalize-space()='Register Vehicle']")).click();

        WebElement StateList = driver.findElement(By.xpath("//span[normalize-space()='Select a State']"));
        StateList.click();
        driver.findElement(By.xpath("//span[normalize-space()='Edo']")).click();
        driver.findElement(By.xpath("//span[normalize-space()='Confirm']")).click();
        //Select select = new Select(StateList);
        //select.selectByVisibleText("Edo");
        //verifying selected state
        //String selected = select.getFirstSelectedOption().getText();
        //System.out.println(selected);

    }

    @When("user enter all vehicle information")
    public void user_enter_all_vehicle_information() {

        driver.findElement(By.xpath("//button[normalize-space()='Start Application']")).click();
        //WebElement errorMsg = driver.findElement(By.tagName("section"));
        WebElement errorMsg = driver.findElement(By.cssSelector("section[aria-label='Notifications alt+T']"));

        String actualError = errorMsg.getText();
        System.out.println(actualError);
        //String expectedError = "You have an incomplete registration. Please complete or cancel it before starting a new one.";
        //Assert.assertEquals(expectedError,actualError);
        //assert.assertEquals(actualError, expectedError);




    }

    @When("user makes payment")
    public void user_makes_payment() {

        System.out.println("pass2");
    }

    @When("user schedule for inspection")
    public void user_schedule_for_inspection() {

        System.out.println("pass3");
    }


}
