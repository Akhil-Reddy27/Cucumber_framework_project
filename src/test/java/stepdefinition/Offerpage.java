package stepdefinition;

import Utils.CommonText;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.testng.Assert;
import pageObject.Offerpageobject;
import pageObject.pageObjectManager;

import java.util.Iterator;
import java.util.Set;

public class Offerpage {
    String offerpageproductname;
    CommonText commonText;


    public Offerpage(CommonText commonText)
    {
        this.commonText = commonText;
    }

    @Then("^user searched with same shortname (.+) in offer page$")
    public void user_searched_with_same_shortname_in_offer_page_to_check_if_product_exist(String pname)throws InterruptedException  {
        switchToOfferpage();

        Thread.sleep(2000);
        Offerpageobject op = commonText.pageobjectmanager.getOfferpageobjectObject(commonText.pageobjectmanager.driver);
        op.seaechByname(pname);
        Thread.sleep(3000);
        offerpageproductname = op.getproductname();
        System.out.println(offerpageproductname+" offer page");
    }

    public void switchToOfferpage(){
        //commonText.driver.findElement(By.linkText("Top Deals")).click();
        Offerpageobject op = commonText.pageobjectmanager.getOfferpageobjectObject(commonText.pageobjectmanager.driver);
        op.clickondealslink();
        commonText.genericutils.switchToChild();




    }

    @Then("to check wheather the product exist")
    public void to_check_wheather_the_product_exist() {
        Assert.assertEquals(commonText.productpagename,offerpageproductname);
    }

}
