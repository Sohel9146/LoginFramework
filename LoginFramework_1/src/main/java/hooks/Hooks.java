package hooks;

import base.BaseClass;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import utilities.DriverFactory;
import utilities.ExtentManager;

public class Hooks {

    @Before
    public void setup()
    {
        ExtentManager.getReportInstance();

//        BaseClass.driver =
//                DriverFactory.initializeBrowser();
        
        BaseClass.driver.set(DriverFactory.initializeBrowser());

//        BaseClass.driver.get(
//        "https://practicetestautomation.com/practice-test-login/");
        
        BaseClass.driver.get().get("https://practicetestautomation.com/practice-test-login/");
    }

    @After
    public void tearDown()
    {
        BaseClass.driver.get().quit();

        ExtentManager.extent.flush();
        
        BaseClass.driver.remove();
    }
}