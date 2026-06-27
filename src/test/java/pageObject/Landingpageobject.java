package pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Landingpageobject {
    public WebDriver driver;

    public Landingpageobject(WebDriver driver)
    {
        this.driver = driver;
    }


    private By search = By.xpath("//input[@type='search']");
    private By name = By.cssSelector("h4.product-name");
    By addq = By.cssSelector("a.increment");
    By addbtn = By.cssSelector(".product-action button");

    public void searchItem(String name)
    {
        driver.findElement(search).sendKeys(name);
    }

    public String getName()
    {
       return driver.findElement(name).getText();
    }
    public String getpagetitle()
    {
        return driver.getTitle();
    }

    public void Add_quantity(int quantity)
    {
        for(int i=1;i<quantity;i++) {
            driver.findElement(addq).click();
        }
    }
    public void add_tocart()
    {
        driver.findElement(addbtn).click();
    }
}
