//package utilities;
//
//import org.openqa.selenium.WebDriver;
//
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//
//import io.github.bonigarcia.wdm.WebDriverManager;
//
//public class DriverFactory 
//{
//
//	public static WebDriver initializeBrowser()
//	{
//		WebDriverManager.chromedriver().setup();
//		
//		ChromeOptions co = new ChromeOptions();
//		
//		co.addArguments("--remote-allow-origins=*");
//		
//		WebDriver driver = new ChromeDriver(co);
//		
//		driver.manage().window().maximize();
//		
//		return driver;
//	}
//	
//}


// For Github 


package utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {

    public static WebDriver initializeBrowser()
    {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options =
                new ChromeOptions();

        String environment =
                System.getProperty("env");

        if("ci".equalsIgnoreCase(environment))
        {
            options.addArguments("--headless=new");

            options.addArguments("--no-sandbox");

            options.addArguments(
                    "--disable-dev-shm-usage");
        }

        WebDriver driver =
                new ChromeDriver(options);

        driver.manage().window().maximize();

        return driver;
    }
}
