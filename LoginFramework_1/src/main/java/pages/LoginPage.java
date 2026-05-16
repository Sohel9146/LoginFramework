package pages;

import org.openqa.selenium.By;

import base.BaseClass;
import utilities.WaitUtility;

public class LoginPage 
{

	By username = By.id("username");
	
	By password = By.id("password");
	
	By submitbtn = By.id("submit");
	
	By successmsg = By.xpath("//h1");
	
	By errormsg_1= By.id("error");
	
	By errormsg_2 = By.id("error");
	
	
	public void enterUserName(String user)
	{
		WaitUtility.waitForElement(username);
		BaseClass.driver.get().findElement(username).sendKeys(user);
	}
	
	public void enterPassword(String pass)
	{
	WaitUtility.waitForElement(password);
	BaseClass.driver.get().findElement(password).sendKeys(pass);	
	}
	
	public void clickSubBtn() throws InterruptedException
	{
		WaitUtility.waitForElement(submitbtn);
		BaseClass.driver.get().findElement(submitbtn).click();
		Thread.sleep(2000);
	}
	
	public String successMsg()
	{
		return BaseClass.driver.get().findElement(successmsg).getText();
	}
	
	public String  errorMsg_1()
	{
		return BaseClass.driver.get().findElement(errormsg_1).getText();
	}
	
	public String errorMsg_2()
	{
		return BaseClass.driver.get().findElement(errormsg_2).getText();
	}
	
	
	
}
