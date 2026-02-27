package testCases;


import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.AccountRegistration;
import pageObjects.HomePage;

public class TC001_AccountRegistrationTest extends BaseClass {
	
	@Test(groups="regression")
	public void verify_account_registration()
	{
		logger.info("***Execution Started***");
		 
		try
		{
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		logger.info("clicked on Myaccount");
		hp.clickRegister();
		logger.info("clicked on Register Link");

		
		AccountRegistration regpage=new AccountRegistration(driver);
		logger.info("Providing Cutomer Details....");
		regpage.setFirstName(randomeString().toUpperCase());
		regpage.setLastName(randomeString().toUpperCase());
		regpage.setEmail(randomeString()+"@gmail.com");
		regpage.setTelephone(randomeNumber());

		String password=randomeAlphaNumeric();
		regpage.setPassword(password);
		regpage.setConfirmPassword(password);
		regpage.setPrivacyPolicy();
		regpage.clickContinue();
		
		logger.info("validating expected msg...");
		String confmsg=regpage.getConfirmationMsg();
		Assert.assertEquals(confmsg, "Your Account Has Been Created!");
		}
		catch(Exception e)
		{
			logger.error("test failed...");
			logger.debug("debug logs... ");
			Assert.fail();
		}
		
		logger.info("***finished testcase***");
			
	}
	
	




}
