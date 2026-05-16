package utilities;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BaseClass;

public class WaitUtility 
{

	public static void waitForElement(By locator) {

	    WebDriverWait wait =  new WebDriverWait(BaseClass.driver.get(), Duration.ofSeconds(10));

	    wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	
	
}
