package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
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

        WebElement RegPending = driver.findElement(By.xpath("//span[normalize-space()='Pending']"));
        click(RegPending);

    }
    @When("user clicks on complete registration")
    public void user_clicks_on_complete_registration() {
        WebElement ComplButton = driver.findElement(By.xpath("//tr[1]/td[6]/button"));
        click(ComplButton);
        WebElement vinloc = driver.findElement(By.name("vehicleIdentificationNumber"));
        click(vinloc);
        sendText("VRS-260119-144174", vinloc);

        //sendText("VRS-260119-144174",VINno);
        //WebElement VehlCat = driver.findElement(By.xpath("//span[contains(normalize-space(),'Enter Vehicle Category')]"));
        //click(VehlCat);
        //WebElement selVehl = driver.findElement(By.xpath("//span[contains(normalize-space(),'private')]"));
        //click(selVehl);

        //WebElement VehlTyp = driver.findElement(By.xpath("//span[contains(normalize-space(),'Enter Vehicle Type')]"));
        //click(VehlTyp);
        //WebElement selTyp = driver.findElement(By.xpath("//span[contains(normalize-space(),'motorcycle')]"));
        //click(selTyp);

        //river.findElement(By.xpath("//span[normalize-space()='Enter Vehicle Category']")).click();
        //selectFromDropDown("private",VehclCat);

        //WebElement SelVehiclTyp = driver.findElement(By.xpath("//span[contains(normalize-space(),'private')]"));
        //SelVehiclTyp.click();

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

    }

    @Then("user enter  vehicle information {string} {string} {string} {string} {string} {string} {string} {string} {string} {string} {string} {string} {string} {string} {string} {string} {string} {string} {string}")
    public void user_enter_vehicle_information(String vin, String vehclCat, String vehclTyp, String vehclUsagTyp, String vehclMake, String vehclModl, String vehclBodyTyp, String vehclTrim, String yrManuf, String vehclCol, String fuelTyp, String transmTyp, String ChasisNumb, String EnginNumb, String enginSiz, String netwght, String grosnetwght, String maxPassng, String numbCyl) {

        //WebElement vinloc = driver.findElement(By.name("vehicleIdentificationNumber"));
        WebElement VehlCatloc = driver.findElement(By.xpath("//span[contains(normalize-space(),'Enter Vehicle Category')]"));
        //click(vinloc);
        //sendText("VRS-260119-144174", vinloc);
        click(VehlCatloc);
        WebElement veklsel = driver.findElement(By.xpath("//span[contains(normalize-space(),'private')]"));
        click(veklsel);
        //
        WebElement typ = driver.findElement(By.xpath("//span[contains(normalize-space(),'Enter Vehicle Type')]"));
        click(typ);
        WebElement Selvehcl = driver.findElement(By.xpath("//span[contains(normalize-space(),'motorcycle')]"));
        click(Selvehcl);
        //


        WebElement vehUsTyp = driver.findElement(By.xpath("//span[contains(normalize-space(),'Select Vehicle Usage Type')]"));
        scrollToElement(vehUsTyp);
        click(vehUsTyp);
        WebElement selvhUsTyp = driver.findElement(By.xpath("//span[contains(normalize-space(),'commercial')]"));
        click(selvhUsTyp);
        //
        WebElement vehmake = driver.findElement(By.xpath("//span[contains(normalize-space(),'Enter Vehicle Make')]"));
        click(vehmake);
        WebElement selvehmak = driver.findElement(By.xpath("//span[contains(normalize-space(),'Acura')]"));
        scrollToElement(selvehmak);
        click(selvehmak);
        //
        WebElement vmodl = driver.findElement(By.xpath("//span[contains(normalize-space(),'Enter Vehicle Model')]"));
        //scrollToElement(vmodl);
        click(vmodl);
        WebElement selVmodln = driver.findElement(By.xpath("//span[contains(normalize-space(),'MDX')]"));
        scrollToElement(selVmodln);
        click(selVmodln);

        System.out.println(" passcheck");

    }
    @Then("user proceeds to make payment")
    public void user_proceeds_to_make_payment() {
        System.out.println("pass");

    }

}
