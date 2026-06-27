package Utils;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class Testbase {
    public WebDriver driver;







    public WebDriver webdrivermanager() throws IOException {
        FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"//src//test//resources//global.properties");
        Properties prop = new Properties();
        prop.load(fis);
        String url = prop.getProperty("qaurl");
        if(driver==null) {
            if(prop.getProperty("browser").equalsIgnoreCase("chrome")) {
                driver = new ChromeDriver();
            }
            else if(prop.getProperty("browser").equalsIgnoreCase("edge"))
            {
                driver = new EdgeDriver();
            }
            driver.get(url);
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
       return driver;
    }
}
