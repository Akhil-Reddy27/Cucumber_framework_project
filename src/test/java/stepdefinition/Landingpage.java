package stepdefinition;

import Utils.CommonText;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import pageObject.Landingpageobject;

import java.util.*;
import java.time.Duration;
import java.util.Iterator;
import pageObject.pageObjectManager;

public class Landingpage {


    String productpagename;
    public WebDriver driver;
    CommonText commonText;
    Landingpageobject lp;

    public Landingpage(CommonText commonText)
    {
        this.commonText = commonText;
        this.lp =commonText.pageobjectmanager.getlandingpageObject(commonText.pageobjectmanager.driver);
    }

    @Given("user is on greencart labding page")
    public void user_is_on_greencart_labding_page() {
        System.out.println(lp.getpagetitle());

    }
    @When("^user searched for shortname (.+) and extracted actual name of the product$")
    public void user_searched_for_shortname_and_extracted_actual_name_of_the_product(String pname) throws InterruptedException {
       commonText.pageobjectmanager.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        //commonText.driver.findElement(By.xpath("//input[@type='search']")).sendKeys(pname);


        lp.searchItem(pname);
        Thread.sleep(3000);
        commonText.productpagename = lp.getName().split("-")[0].trim();
        System.out.println(commonText.productpagename+" product page");


    }

    @Then("^added (.+) items to the cart$")
    public void add_item_to_cart(int quantity)throws InterruptedException
    {

            lp.Add_quantity(quantity);
            Thread.sleep(2000);
            lp.add_tocart();

    }



}
