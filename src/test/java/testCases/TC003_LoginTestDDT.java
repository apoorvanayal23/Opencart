package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginTestDDT extends BaseClass {
	
	@Test(dataProvider= "LoginData", dataProviderClass= DataProviders.class)
	public void verifyLoginDDT(String email, String pwd, String exp) throws InterruptedException
	{
		try {
		logger.info("****Test case TC003_LoginTestDDT started****");
		HomePage hp= new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		
		LoginPage lp= new LoginPage(driver);
		logger.info("Entering the login creds");
		lp.setEmail(email);
		lp.setPassword(pwd);
		lp.clickLogin();
		logger.info("Clicked on Login...");
		
		Thread.sleep(3000);
		MyAccountPage map= new MyAccountPage(driver);
		boolean targetpage= map.isMyAccountPageExists();
		
		if(exp.equalsIgnoreCase("valid"))
		{
			if(targetpage==true)
			{
				map.clickLogout();
				Assert.assertTrue(true);
			}
			else
			{
				Assert.assertTrue(false);
			}
		}
		if(exp.equalsIgnoreCase("invalid"))
		{
			if(targetpage==true)
			{
				map.clickLogout();
				Assert.assertTrue(false);
			}
			else
			{
				Assert.assertTrue(true);
			}
		}
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		logger.info("Finished Test case TC003_LoginTestDDT");
	}

}
