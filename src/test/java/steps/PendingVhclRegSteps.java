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
        WebElement regVehcl = driver.findElement(By.xpath("//button[normalize-space()='Register Vehicle']"));
        click(regVehcl);
        WebElement newVehcl = driver.findElement(By.xpath("//button[normalize-space()='New Vehicle']"));
        click(newVehcl);
        WebElement vehicle = driver.findElement(By.xpath("//button[normalize-space()='My Vehicles']"));
        String myVehicle = vehicle.getText();
        //System.out.println(myVehicle);
        click(vehicle);

        WebElement RegPending = driver.findElement(By.xpath("//span[normalize-space()='Pending']"));
        waitForElementToBeClickAble(RegPending);
        click(RegPending);

    }
    @When("user clicks on complete registration")
    public void user_clicks_on_complete_registration() {
        //Fill all vehicle details here
        getwait();
        //WebElement pFrame = driver.findElement(By.xpath("//div[4]/div/div[2]"));
        //driver.switchTo().frame(pFrame);
        WebElement ComplButton = driver.findElement(By.xpath("//tr[1]/td[6]/button"));
        jsScroll(ComplButton);
        //waitForElementToBeClickAble(ComplButton);
        click(ComplButton);

    }

    @Then("user enter  vehicle information {string} {string} {string} {string} {string} {string} {string} {string} {string} {string} {string} {string} {string} {string} {string} {string} {string} {string} {string}")
    public void user_enter_vehicle_information(String vin, String vehclCat, String vehclTyp, String vehclUsagTyp, String vehclMake, String vehclModl, String vehclBodyTyp, String vehclTrim, String yrManuf, String vehclCol, String fuelTyp, String transmTyp, String ChasisNumb, String EnginNumb, String enginSiz, String netwght, String grosnetwght, String maxPassng, String numbCyl) {

        WebElement vinloc = driver.findElement(By.name("vehicleIdentificationNumber"));
        click(vinloc);
        sendText("VRS-260119-144174", vinloc);
        //
        WebElement VehlCatloc = driver.findElement(By.xpath("//span[contains(normalize-space(),'Enter Vehicle Category')]"));
        click(VehlCatloc);
        WebElement veklsel = driver.findElement(By.xpath("//span[contains(normalize-space(),'private')]"));
        scrollToElement(veklsel);
        click(veklsel);
        //
        WebElement typ = driver.findElement(By.xpath("//span[contains(normalize-space(),'Enter Vehicle Type')]"));
        click(typ);
        WebElement Selvehcl = driver.findElement(By.xpath("//span[contains(normalize-space(),'bus')]"));
        scrollToElement(Selvehcl);
        click(Selvehcl);
        //
        WebElement vehUsTyp = driver.findElement(By.xpath("//span[contains(normalize-space(),'Select Vehicle Usage Type')]"));
        //scrollToElement(vehUsTyp);
        click(vehUsTyp);
        WebElement selvhUsTyp = driver.findElement(By.xpath("//span[contains(normalize-space(),'commercial')]"));
        scrollToElement(selvhUsTyp);
        click(selvhUsTyp);
        //
        WebElement vehmake = driver.findElement(By.xpath("//span[contains(normalize-space(),'Enter Vehicle Make')]"));
        click(vehmake);
        WebElement selvehmak = driver.findElement(By.xpath("//span[contains(normalize-space(),'Acura')]"));
        scrollToElement(selvehmak);
        click(selvehmak);
        //
        WebElement vmodl = driver.findElement(By.xpath("//span[contains(normalize-space(),'Enter Vehicle Model')]"));
        click(vmodl);
        WebElement selVmodln = driver.findElement(By.xpath("//span[contains(normalize-space(),'MDX')]"));
        scrollToElement(selVmodln);
        click(selVmodln);
        //

        WebElement vehBtyp = driver.findElement(By.xpath("//span[contains(normalize-space(),'Vehicle Body Type')]"));
        //scrollToElement(vehBtyp);
        click(vehBtyp);
        WebElement selvehbtyp = driver.findElement(By.xpath("//span[normalize-space()='SUV']"));
        scrollToElement(selvehbtyp);
        click(selvehbtyp);
        //
        WebElement vehclTrm = driver.findElement(By.xpath("//span[contains(normalize-space(),'Enter Vehicle Trim')]"));
        //scrollToElement(vehclTrm);
        click(vehclTrm);
        WebElement selVehclTrm = driver.findElement(By.xpath("//span[normalize-space()='4dr SUV (3.5L 6cyl 6A)']"));
        scrollToElement(selVehclTrm);
        selVehclTrm.click();


    }
    @Then("user proceeds to make payment")
    public void user_proceeds_to_make_payment() {
        System.out.println("pass");

    }

}
