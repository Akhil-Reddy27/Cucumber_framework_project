Feature:  place order for products
@Placeorder
  Scenario Outline: search experience in product page
    Given user is on greencart labding page
    When user searched for shortname <Name> and extracted actual name of the product
    And added <quantity> items to the cart
    Then user proceeds to the checkout and validate the <Name> present in checkout
    And verify user had ability to enter promo code and place the order

    Examples:
      | Name | |quantity|
      | tom  |  |2      |
      | beet |  |3      |
      | pot  |  |4      |
