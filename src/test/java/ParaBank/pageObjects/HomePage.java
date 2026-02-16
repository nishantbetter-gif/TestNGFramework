package ParaBank.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	WebDriver ldriver;
	
	public HomePage(WebDriver rdriver)
	{
		ldriver=rdriver;
		
		PageFactory.initElements(rdriver,this);;
	}

	@FindBy(xpath="//div//h1")
	WebElement WelcomeTxt;
	
	public boolean WelcomeTxtPresence()
	{
		return WelcomeTxt.isDisplayed();
	}
	
}
