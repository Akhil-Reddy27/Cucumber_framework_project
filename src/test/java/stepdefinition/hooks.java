package stepdefinition;

import Utils.CommonText;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import java.io.*;

import java.io.IOException;

public class hooks {
    public CommonText commonText;


    public hooks(CommonText commonText)
    {
        this.commonText = commonText;
    }

    @After
    public void Aftersceanrio() throws IOException {
        commonText.testbase.webdrivermanager().quit();

    }

    @AfterStep
    public void Addcscreenshot(Scenario scenario) throws IOException {
        if(scenario.isFailed())
        {
            File sp = ((TakesScreenshot)commonText.testbase.webdrivermanager()).getScreenshotAs(OutputType.FILE);
            byte[] fp = FileUtils.readFileToByteArray(sp);
            scenario.attach(fp,"image/png","image");
        }

    }
}
