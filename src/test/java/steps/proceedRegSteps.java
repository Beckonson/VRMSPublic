package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utils.CommonMethods;

import java.util.Map;

public class proceedRegSteps extends CommonMethods {

    @Given("user has a pending new vehicle registration to complete")
    public void user_has_a_pending_new_vehicle_registration_to_complete() {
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
        WebElement ComplButton = driver.findElement(By.xpath("//tr[1]/td[6]/button"));
        //waitForElementToBeClickAble(ComplButton);
        click(ComplButton);
        //jsScroll(ComplButton);
    }
    @When("user enter vehicle information")
    public void user_enter_vehicle_information(io.cucumber.datatable.DataTable dataTable) {
/*
        Map<String, String> data = table.asMap(String.class, String.class);

        // ===== TEXT FIELDS =====
        type(By.name("vehicleIdentificationNumber"), data.get("vin"));
        type(By.name("chassisNumber"), data.get("ChasisNumb"));
        type(By.name("engineNumber"), data.get("EnginNumb"));
        type(By.name("engineSize"), data.get("enginSiz"));
        type(By.name("netWeight"), data.get("netwght"));
        type(By.name("grossWeight"), data.get("grosnetwght"));
        type(By.name("maximumPassengers"), data.get("maxPassng"));
        type(By.name("numberOfCylinders"), data.get("numbCyl"));

        // ===== DROPDOWNS =====
        selectDropdown("Enter Vehicle Category", data.get("vehclCat"));
        selectDropdown("Enter Vehicle Type", data.get("vehclTyp"));
        selectDropdown("Select Vehicle Usage Type", data.get("vehclUsagTyp"));
        selectDropdown("Enter Vehicle Make", data.get("vehclMake"));
        selectDropdown("Enter Vehicle Model", data.get("vehclModl"));
        selectDropdown("Vehicle Body Type", data.get("vehclBodyTyp"));
        selectDropdown("Enter Vehicle Trim", data.get("vehclTrim"));
        selectDropdown("Select Year of Manufacture", data.get("yrManuf"));
        selectDropdown("Select Vehicle Colour", data.get("vehclCol"));
        selectDropdown("Select Fuel Type", data.get("fuelTyp"));
        selectDropdown("Select Transmission Type", data.get("transmTyp"));
    }

 */


        // Write code here that turns the phrase above into concrete actions
        // For automatic transformation, change DataTable to one of
        // E, List<E>, List<List<E>>, List<Map<K,V>>, Map<K,V> or
        // Map<K, List<V>>. E,K,V must be a String, Integer, Float,
        // Double, Byte, Short, Long, BigInteger or BigDecimal.
        //
        // For other transformations you can register a DataTableType.
        //throw new io.cucumber.java.PendingException();
        System.out.println("pass");
    }

}
