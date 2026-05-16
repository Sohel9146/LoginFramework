package stepdefinitions;

import java.io.IOException;


import utilities.ScreenshotUtility;

import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;


import com.aventstack.extentreports.Status;

import utilities.ExtentManager;


import com.aventstack.extentreports.Status;

import utilities.ExtentManager;
import utilities.ExtentTestManager;

import utilities.ExcelUtility;

public class stepdefinations 
{

	LoginPage lp = new LoginPage();
	
	@When("user enters valid username")
	public void user_enters_valid_username() throws IOException 
	{
		
		lp.enterUserName(ExcelUtility.getData(1, 0));
	
	}

	@And("user enters valid password")
	public void user_enters_valid_password() throws IOException 
	{
		
	lp.enterPassword(ExcelUtility.getData(1, 1));  
	
	}

	@And("user clicks submit button")
	public void user_clicks_submit_button() throws InterruptedException 
	{
		
	lp.clickSubBtn();    
	
	}

//	@Then("user should login successfully")
//	public void user_should_login_successfully() 
//	{
//	
//		String actualMessage =	lp.successMsg();
//		Assert.assertEquals(actualMessage,"Logged In Successfully");
//		
//	}
	
	@Then("user should login successfully")
	public void user_should_login_successfully()
	{
	    ExtentTestManager.test =ExtentManager.extent.createTest("Valid Login Test");

	    String actualMessage = lp.successMsg();

	    if(actualMessage.equals(
	            "Logged In Successfully"))
	    {
	        ExtentTestManager.test.log(
	                Status.PASS,
	                "Login successful");

	        Assert.assertTrue(true);
	    }
	    else
	    {
	        ExtentTestManager.test.log(
	                Status.FAIL,
	                "Login failed");

	        Assert.fail();
	    }
	}
	
	
	
	
	
//	NEGATIVE TESTING
	

	@When("user enters invalid username")
	public void user_enters_invalid_username() throws IOException 
	{
		lp.enterUserName(ExcelUtility.getData(2, 0));
	}

	@And("user enters invalid password")
	public void user_enters_invalid_password() throws IOException 
	{
		lp.enterPassword(ExcelUtility.getData(2, 1));
	}
	
	@Then("error message should display")
	public void error_message_should_display() throws IOException
	{
	    ExtentTestManager.test  = ExtentManager.extent.createTest("Invalid Login Test");

	    String actualError = lp.errorMsg_1();

	    if(actualError.equals(
	            "Your username is invalid!"))
	    {
	        ExtentTestManager.test.log(
	                Status.PASS,
	                "Error message validated");
	    }
	    else
	    {
	        ExtentTestManager.test.log(
	                Status.FAIL,
	                "Wrong error message");
	        
	        ScreenshotUtility.captureScreenshot("Invalid_Login_Failure");
	        Assert.fail();
	    }
	}
	
	
	
	
	
	
		
//	NEGATIVE TESTING WITH INVALID USERNAME AND VALID PASSWORD
	
	@Then("username error message should display")
	public void username_error_message_should_display() throws IOException 
	{
//	 String invalidUserName =	lp.errorMsg_1();
//	 Assert.assertEquals(invalidUserName, "Your username is invalid!");
		
		ExtentTestManager.test  = ExtentManager.extent.createTest("Invalid Username With Valid Password");

	    String invalidUserName = lp.errorMsg_1();

	    if(invalidUserName.equals(
	            "Your username is invalid!"))
	    {
	        ExtentTestManager.test.log(
	                Status.PASS,
	                "Invalid Username message validated");
	    }
	    else
	    {
	        ExtentTestManager.test.log(
	                Status.FAIL,
	                "Wrong Username message");
	        
	        ScreenshotUtility.captureScreenshot("Invalid_Username_With_Valid_Password");
	        Assert.fail();
	    }
	 
	}
	
	
	
	
	
	
//	NEGATIVE TESTING WITH VALID USERNAME AND INVALID PASSWORD
	
	@Then("password error message should display")
	public void password_error_message_should_display() throws IOException 
	{
	 
//	String invalidPassword = 	lp.errorMsg_2();
//	Assert.assertEquals(invalidPassword, "Your password is invalid!");
		
		ExtentTestManager.test  = ExtentManager.extent.createTest("Valid Username With Invalid Password");

	    String invalidPassword = lp.errorMsg_2();

	    if(invalidPassword.equals(
	            "Your password is invalid!"))
	    {
	        ExtentTestManager.test.log(
	                Status.PASS,
	                "Invalid Password message validated");
	    }
	    else
	    {
	        ExtentTestManager.test.log(
	                Status.FAIL,
	                "Wrong Password message");
	        
	        ScreenshotUtility.captureScreenshot("Valid_Username_With_Invalid_Password");
	        Assert.fail();
	    }
		
	}
	
}

