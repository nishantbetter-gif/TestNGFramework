package ParaBank.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {
	
	WebDriver ldriver;
	
	public RegisterPage(WebDriver rdriver)
	{
		ldriver=rdriver;
		
		PageFactory.initElements(rdriver,this);
		
	}

	@FindBy(xpath="//input[@name='customer.firstName']")
	WebElement FirstName;
	
	@FindBy(xpath="//input[@name='customer.lastName']")
	WebElement lastName;
	
	@FindBy(xpath="//input[@name='customer.address.street']")
	WebElement Address;
	
	@FindBy(xpath="//input[@name='customer.address.city']")
	WebElement City;
	
	@FindBy(xpath="//input[@name='customer.address.state']")
	WebElement State;
	
	@FindBy(xpath="//input[@name='customer.address.zipCode']")
	WebElement ZipCode;
	
	@FindBy(xpath="//input[@name='customer.phoneNumber']")
	WebElement PhoneNumber;
	
	@FindBy(xpath="//input[@name='customer.ssn']")
	WebElement SSN;
	
	@FindBy(xpath="//input[@name='customer.username']")
	WebElement username;

	@FindBy(xpath="//input[@name='customer.password']")
	WebElement password;
	
	@FindBy(xpath="//input[@name='repeatedPassword']")
	WebElement confirmpassword;

	@FindBy(xpath="//input[@value='Register']")
	WebElement RegisterBtn;

	public void EnteringInfo()
	{
		FirstName.sendKeys("Nishant");
		lastName.sendKeys("Jha");
		Address.sendKeys("336 C/2 GovindPuri New Delhi");
		City.sendKeys("New Delhi");
		State.sendKeys("Delhi");
		ZipCode.sendKeys("110019");
		PhoneNumber.sendKeys("08700452628");
		SSN.sendKeys("2801998");
		username.sendKeys("Nishant2207");
		password.sendKeys("Nishant2207");
		confirmpassword.sendKeys("Nishant2207");
	}
public void RegisterClick()
{
	RegisterBtn.click();
	}
}
