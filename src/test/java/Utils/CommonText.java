package Utils;

import org.openqa.selenium.WebDriver;
import pageObject.pageObjectManager;

import java.io.IOException;

public class CommonText {
    public WebDriver driver;
    public String productpagename;
    public pageObjectManager pageobjectmanager;
    public Testbase testbase;
    public  genericutils genericutils;

    public CommonText() throws IOException {
        testbase = new Testbase();
        pageobjectmanager = new pageObjectManager(testbase.webdrivermanager());
        genericutils = new genericutils(testbase.webdrivermanager());
    }
}
