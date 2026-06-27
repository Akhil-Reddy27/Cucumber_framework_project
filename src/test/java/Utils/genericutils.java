package Utils;

import org.openqa.selenium.WebDriver;

import java.util.Iterator;
import java.util.Set;

public class genericutils {

    public WebDriver driver;

    public  genericutils(WebDriver driver)
    {
        this.driver = driver;
    }

    public void switchToChild()
    {
        Set<String> s1 = driver.getWindowHandles();
        Iterator<String> i1 = s1.iterator();
        String parent = i1.next();
        String child = i1.next();
        driver.switchTo().window(child);
    }
}
