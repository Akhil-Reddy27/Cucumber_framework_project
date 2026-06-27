package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Checkoutpageobject {

    public WebDriver driver;

    public Checkoutpageobject(WebDriver driver)
    {
        this.driver = driver;
    }
 By cartbag = By.cssSelector("[alt='Cart']");
    By checkoutbtn = By.xpath("//button[contains(text(),'PROCEED TO CHECKOUT')]");
By promobtn = By.cssSelector(".promoBtn");
By placeorder = By.xpath("//button[contains(text(),'Place Order')]");
By checkname = By.xpath("//p[@class='product-name']");

public void checkoutpage()
{
    driver.findElement(cartbag).click();
    driver.findElement(checkoutbtn).click();
}

public boolean verifypromo()
{
    return driver.findElement(promobtn).isDisplayed();
}

public boolean verifyplaceorder()
{
    return driver.findElement(placeorder).isDisplayed();
}

public String checkoutname()
{
    return driver.findElement(checkname).getText();
}

}
