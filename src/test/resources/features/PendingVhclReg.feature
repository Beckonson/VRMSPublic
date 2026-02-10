Feature: Completing Pending Vehicle Reg Flow
  Background:
    Given User navigate to VRSMS public portal
    When user enter valid email and password
    And user checks terms and condition
    And clicks on continue
    Then user is successfully logged in

  @smoke3
  Scenario: Pending Registration
    Given user has a pending new vehicle registation to complete
    When user clicks on complete registration
    And user enter  vehicle information "vin" "vehclCat" "vehclTyp" "vehclUsagTyp" "vehclMake" "vehclModl" "vehclBodyTyp" "vehclTrim" "yrManuf" "vehclCol" "vehclFuelTyp" "vehclTransmTyp" "ChasisNumb" "EnginNumb" "enginSiz" "netwght" "grosnetwght" "maxPassng" "numbCyl"
    And user proceeds to make payment