package ParaBank.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	WebDriver ldriver;
	
	public LoginPage(WebDriver rdriver) {
		
		ldriver=rdriver;
		PageFactory.initElements(rdriver,this);
	}

	
	
	
	@FindBy(xpath="//input[@name='username']")
	WebElement UsernameInp;
	
	public void UsernameAction(String username)
	{
		UsernameInp.sendKeys(username);
	}
	
	@FindBy(xpath="//input[@name='password']")
	WebElement PasswordInp;
	
	public void PasswordAction(String password)
	{
		PasswordInp.sendKeys(password);
	}
	
	@FindBy(xpath="//input[@value='Log In']")
	WebElement LoginBtn;
	
	public void LoginBtnAction()
	{
		LoginBtn.click();
	}
	
	@FindBy(xpath="//a[text()='Register']")
	WebElement RegisterBtn;
	
	public void RegisterClick()
	{
		RegisterBtn.click();
	}
	
}
