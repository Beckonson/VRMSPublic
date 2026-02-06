package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utils.CommonMethods;

public class PendingVhclRegSteps extends CommonMethods {
    @Given("user has a pending new vehicle registation to complete")
    public void user_has_a_pending_new_vehicle_registation_to_complete() {
        driver.findElement(By.xpath("//button[normalize-space()='Register Vehicle']")).click();
        driver.findElement(By.xpath("//button[normalize-space()='New Vehicle']")).click();
        WebElement vehicle = driver.findElement(By.xpath("//button[normalize-space()='My Vehicles']"));
        String MyVehicle = vehicle.getText();
        System.out.println(MyVehicle);
        vehicle.click();

        driver.findElement(By.xpath("//span[normalize-space()='Pending']")).click();
        driver.findElement(By.xpath("//tr[1]/td[6]/button")).click();
    }
    @When("user clicks on complete registration")
    public void user_clicks_on_complete_registration() {
        WebElement VINno = driver.findElement(By.name("vehicleIdentificationNumber"));
        VINno.click();
        VINno.sendKeys("VRS-260119-144174");
        WebElement VehclCat = driver.findElement(By.xpath("//span[normalize-space()='Enter Vehicle Category']"));
        VehclCat.click();
        driver.findElement(By.xpath("//span[normalize-space()='private']")).click();

        //driver.findElement(By.xpath("//span[normalize-space()='Enter Vehicle Type']")).click();
        //driver.findElement(By.xpath("//span[normalize-space()='motorcycle']")).click();

        //driver.findElement(By.xpath("//span[normalize-space()='Select Vehicle Usage Type']")).click();

        //driver.findElement(By.xpath("//span[normalize-space()='commercial']")).click();

        //driver.findElement(By.xpath("//span[normalize-space()='Select Vehicle Usage Type']")).click();
        //driver.findElement(By.xpath("//span[normalize-space()='personal']")).click();


        //Fill all vehicle details here
        //getwait();
        //driver.findElement(By.xpath("//label[normalize-space()='Vehicle Identification Number (VIN)']"));
        //getwait();
        //VINs.sendKeys("VRS-260119-144174");
        //driver.findElement(By.xpath("//span[normalize-space()='Enter Vehicle Category']")).click();
        //driver.findElement(By.xpath("//span[normalize-space()='private']")).click();
        System.out.println("pass2");
    }
    @When("user enter  vehicle information")
    public void user_enter_vehicle_information() {
        System.out.println("pass2");
    }
    @When("user proceeds to make payment")
    public void user_proceeds_to_make_payment() {

        System.out.println("pass2");
    }
}
