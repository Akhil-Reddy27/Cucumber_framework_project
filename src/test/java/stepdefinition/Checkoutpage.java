package stepdefinition;

import Utils.CommonText;
import io.cucumber.java.en.Then;
import junit.framework.Assert;
import org.openqa.selenium.WebDriver;
import pageObject.Checkoutpageobject;

public class Checkoutpage {

    public WebDriver driver;
    CommonText commonText;
    public Checkoutpageobject checkoutpageobject;
     String checkprodutname;
    public Checkoutpage(CommonText commonText)
    {
        this.commonText = commonText;
       this. checkoutpageobject = commonText.pageobjectmanager.getCheckoutpageobject(commonText.pageobjectmanager.driver);
    }

    @Then("verify user had ability to enter promo code and place the order")
    public void verify_user_had_ability_to_enter_promocode_and_place_the_order()
    {

        Assert.assertTrue(checkoutpageobject.verifypromo());
        Assert.assertTrue(checkoutpageobject.verifyplaceorder());
    }

    @Then("^user proceeds to the checkout and validate the (.+) present in checkout$")
    public void proceeds_to_the_checkout(String name) throws  InterruptedException
    {
        checkoutpageobject.checkoutpage();
        Thread.sleep(3000);
      checkprodutname =  checkoutpageobject.checkoutname().split("-")[0].trim();
      Assert.assertEquals(commonText.productpagename,checkprodutname);

    }

}
