package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegisterationPage;
import testBase.BaseClass;

public class TC001_RegisterationTest extends BaseClass {
	
	@Test(groups= {"Regression","Master"})
	public void verifyAccountRegisteration() throws InterruptedException
	{
		try {
		logger.info("****Test case TC001_RegisterationTest started****");
		HomePage hp= new HomePage(driver);
		hp.clickMyAccount();
		logger.info("Clicked on My Account...");
		hp.clickRegister();
		logger.info("Clicked on Register...");
		
		RegisterationPage rp= new RegisterationPage(driver);
		logger.info("Entering the customer details");
		rp.setFirstname(randomString().toUpperCase());
		rp.setLastname(randomString().toUpperCase());
		rp.setEmail(randomString()+"@gmail.com");
		rp.setTelephone(randomNumber());
		
		String password= randomAlphaNumeric();
		rp.setPassword(password);
		rp.setConfirmPassword(password);
		
		rp.clickAgree();
		rp.clickSubmit();
		logger.info("Clicked on Submit...");
		
		Thread.sleep(3000);
		String confirmMessage= rp.setConfirmMsg();
		
		if(confirmMessage.equals("Your Account Has Been Created!"))
		{
			Assert.assertTrue(true);
			logger.info("Account has been successfully created!");
		}
		else
		{
			logger.error("Test failed");
			logger.debug("Debug logs...");
			Assert.assertTrue(false);
		}
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		logger.info("Finished Test case TC001_RegisterationTest");
	}

}
