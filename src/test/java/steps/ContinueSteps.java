package steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import pages.proceedRegPage;
import utils.CommonMethods;

public class ContinueSteps extends CommonMethods {
    @Given("user continue pending new vehicle registation")
    public void userContinuePendingNewVehicleRegistation() {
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

    @When("proceeds to complete registration")
    public void proceedsToCompleteRegistration() {
        WebElement ComplButton = driver.findElement(By.xpath("//tr[1]/td[6]/button"));
        //waitForElementToBeClickAble(ComplButton);
        click(ComplButton);
        //jsScroll(ComplButton);
    }


        @And("user enter  vehicle information <vin> <vehclCat> <vehclTyp> <vehclUsagTyp> <vehclMake> <vehclModl> <vehclBodyTyp> <vehclTrim> <yrManuf> <vehclCol> <fuelTyp> <transmTyp> <ChasisNumb> <EnginNumb> <enginSiz> <netwght> <grosnetwght> <maxPassng> <numbCyl>")
        public void userEnterVehicleInformationVinVehclCatVehclTypVehclUsagTypVehclMakeVehclModlVehclBodyTypVehclTrimYrManufVehclColFuelTypTransmTypChasisNumbEnginNumbEnginSizNetwghtGrosnetwghtMaxPassngNumbCyl() {
            //PendingPage pendingPage = new PendingPage();
            proceedRegPage regPage = new proceedRegPage();
            WebElement vinloc = driver.findElement(By.name("vehicleIdentificationNumber"));
            click(regPage.vinloc);
            sendText("vin", regPage.vinloc);
            sendText("VRS-260119-144174",regPage.vinloc);
            //sendText(vinValue, regPage.vinloc);

            WebElement VehlCatloc = driver.findElement(By.xpath("//span[contains(normalize-space(),'Enter Vehicle Category')]"));
            click(regPage.VehlCatloc);
            WebElement veklsel = driver.findElement(By.xpath("//span[contains(normalize-space(),'private')]"));
            click(regPage.veklsel);

            WebElement typ = driver.findElement(By.xpath("//span[contains(normalize-space(),'Enter Vehicle Type')]"));
            click(regPage.typ);
            WebElement Selvehcl = driver.findElement(By.xpath("//span[contains(normalize-space(),'bus')]"));
            scrollToElement(regPage.Selvehcl);
            click(regPage.Selvehcl);

            WebElement vehUsTyp = driver.findElement(By.xpath("//span[contains(normalize-space(),'Select Vehicle Usage Type')]"));
            scrollToElement(regPage.vehUsTyp);
            click(regPage.vehUsTyp);
            WebElement selvhUsTyp = driver.findElement(By.xpath("//span[contains(normalize-space(),'commercial')]"));
            scrollToElement(selvhUsTyp);
            click(regPage.selvhUsTyp);

            WebElement vehmake = driver.findElement(By.xpath("//span[contains(normalize-space(),'Enter Vehicle Make')]"));
            click(regPage.vehmake);
            WebElement selvehmak = driver.findElement(By.xpath("//span[contains(normalize-space(),'Acura')]"));
            click(regPage.selvehmak);

            WebElement vmodl = driver.findElement(By.xpath("//span[contains(normalize-space(),'Enter Vehicle Model')]"));
            click(regPage.vmodl);
            WebElement selVmodln = driver.findElement(By.xpath("//span[contains(normalize-space(),'MDX')]"));
            click(regPage.selVmodln);

            WebElement vehBtyp = driver.findElement(By.xpath("//span[contains(normalize-space(),'Vehicle Body Type')]"));
            click(regPage.vehBtyp);
            WebElement selvehbtyp = driver.findElement(By.xpath("//span[normalize-space()='SUV']"));
            click(regPage.selvehbtyp);

            WebElement vehclTrm = driver.findElement(By.xpath("//span[contains(normalize-space(),'Enter Vehicle Trim')]"));
            scrollToElement(regPage.vehclTrm);
            click(regPage.vehclTrm);
            WebElement selVehclTrm = driver.findElement(By.xpath("//span[normalize-space()='4dr SUV (3.5L 6cyl 6A)']"));
            click(regPage.selVehclTrm);

            WebElement manYr = driver.findElement(By.xpath("//span[contains(normalize-space(),'Enter Year of Manufacture')]"));
           manYr.click();
            WebElement selmanYr = driver.findElement(By.xpath("//span[contains(normalize-space(),'2020')]"));
            click(selmanYr);


            System.out.println(" pass");

        }


}


