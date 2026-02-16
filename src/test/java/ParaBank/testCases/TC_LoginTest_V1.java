package ParaBank.testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import ParaBank.pageObjects.HomePage;
import ParaBank.pageObjects.LoginPage;


public class TC_LoginTest_V1 extends BaseClass {
	
	@Test
	public void LoginVerification() throws InterruptedException
	{
		try {
		logger.info("---Testing TC---");
		LoginPage lp;
		lp=new LoginPage(driver);
		
		logger.info("---Entering Credentials---");
		lp.UsernameAction(rg.username());
		lp.PasswordAction(rg.password());
		lp.LoginBtnAction();
		
		HomePage hp=new HomePage(driver);
		Assert.assertTrue(hp.WelcomeTxtPresence());
		

	}
		
		catch(Exception e)
		{
			logger.error("Failed");
			logger.debug("Debug logs");
			Assert.fail();
		}
		
		logger.info("---Finishing"
				+ "---");
	}

}
