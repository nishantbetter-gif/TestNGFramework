package ParaBank.testCases;

import org.testng.annotations.Test;

import ParaBank.pageObjects.LoginPage;
import ParaBank.pageObjects.RegisterPage;

public class TC_RegistrationTest_V1 extends BaseClass {

	@Test
	public void RegistrationTest()
	{
		try {
			logger.info("Starting TC");
		LoginPage lp=new LoginPage(driver);
		lp.RegisterClick();
		
		RegisterPage register=new RegisterPage(driver);
		register.EnteringInfo();
		register.RegisterClick();}
		
		catch(Exception e)
		{
			logger.debug("Failed");
			logger.info(e.getMessage());
					
		}
	}
	
}
