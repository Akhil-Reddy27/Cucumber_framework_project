Feature: serach and place order for products

  @Offerpage
  Scenario Outline: serach experience in both home and offers page
    Given user is on greencart labding page
    When user searched for shortname <Name> and extracted actual name of the product
    Then user searched with same shortname <Name> in offer page
    And to check wheather the product exist

    Examples:
    |Name|
    |tom |
    |beet|
    |pot |
