package pageObject;

import org.openqa.selenium.WebDriver;

public class pageObjectManager {
    public WebDriver driver;
    public Landingpageobject lp;
    public Offerpageobject op;
    public Checkoutpageobject cp;

    public pageObjectManager(WebDriver driver)
    {
        this.driver = driver;
    }

    public Landingpageobject getlandingpageObject(WebDriver driver)
    {
        return new Landingpageobject(driver);

    }

    public Offerpageobject getOfferpageobjectObject(WebDriver driver)
    {
        return new Offerpageobject(driver);

    }
    public Checkoutpageobject getCheckoutpageobject(WebDriver driver)
    {
        return new Checkoutpageobject(driver);
    }

}
