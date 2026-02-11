Feature: Proceeding a pending registration flow

  Background:
    Given User navigate to VRSMS public portal
    When user enter valid email and password
    And user checks terms and condition
    And clicks on continue
    Then user is successfully logged in

@smoke5
  Scenario Outline: Pending Registration
    Given user has a pending new vehicle registration to complete
    When user clicks on complete registration
    And user enter vehicle information
      | vin          | <vin>          |
      | vehclCat     | <vehclCat>     |
      | vehclTyp     | <vehclTyp>     |
      | vehclUsagTyp | <vehclUsagTyp> |
      | vehclMake    | <vehclMake>    |
      | vehclModl    | <vehclModl>    |
      | vehclBodyTyp | <vehclBodyTyp> |
      | vehclTrim    | <vehclTrim>    |
      | yrManuf      | <yrManuf>      |
      | vehclCol     | <vehclCol>     |
      | fuelTyp      | <fuelTyp>      |
      | transmTyp    | <transmTyp>    |
      | ChasisNumb   | <ChasisNumb>   |
      | EnginNumb    | <EnginNumb>    |
      | enginSiz     | <enginSiz>     |
      | netwght      | <netwght>      |
      | grosnetwght  | <grosnetwght>  |
      | maxPassng    | <maxPassng>    |
      | numbCyl      | <numbCyl>      |

    Examples:
      | vin      | vehclCat | vehclTyp | vehclUsagTyp | vehclMake | vehclModl | vehclBodyTyp | vehclTrim | yrManuf | vehclCol | fuelTyp | transmTyp | ChasisNumb | EnginNumb | enginSiz | netwght | grosnetwght | maxPassng | numbCyl |
      | VRS12345 | private  | bus      | commercial   | Acura     | MDX       | SUV          | 4dr SUV   | 2023    | Black    | petrol  | automatic | CH12345    | EN67890  | 2        | 2000    | 2500        | 5         | 6       |