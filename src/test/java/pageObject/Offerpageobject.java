package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Offerpageobject {
    public WebDriver driver;
    public Offerpageobject(WebDriver driver)
    {
        this.driver = driver;
    }


   private By dealslink = By.linkText("Top Deals");
   private By searchname = By.id("search-field");
   private By name = By.cssSelector("tr td:nth-child(1)");

    public void clickondealslink()
    {
        driver.findElement(dealslink).click();
    }
    public void seaechByname(String name)
    {
        driver.findElement(searchname).sendKeys(name);
    }
    public String getproductname()
    {
        return driver.findElement(name).getText();
    }



}
