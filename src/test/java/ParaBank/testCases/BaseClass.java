package ParaBank.testCases;

import java.time.Duration;

import org.apache.logging.log4j.*;
//import org.apache.logging.log4j.LogManager;
//import org.apache.logging.log4j.core.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import ParaBank.utilities.ReadConfig;

public class BaseClass {
	
	public static WebDriver driver;
	public static JavascriptExecutor js;
	public static TakesScreenshot ts;
	public static WebDriverWait mywait;
	public static Logger logger; //log4j2
	public static ReadConfig rg=new ReadConfig();
	
	
//	public String baseUrl="https://parabank.parasoft.com/parabank/index.htm?ConnType=JDBC";
//	public String username="Nishant2207";
//	public String Password="Nishant2207";
	
	
	@Parameters("browser")
	@BeforeClass
	public void Setup(String br)
	{
		logger=LogManager.getLogger(this.getClass());
		
		if(br.equals("chrome")) driver=new ChromeDriver();
		else if(br.equals("firefox")) driver=new FirefoxDriver();
		else if(br.equals("edge")) driver=new EdgeDriver();
	
		driver.get(rg.GetAppUrl());
		driver.manage().deleteAllCookies();
		mywait=new WebDriverWait(driver,Duration.ofSeconds(10));
		ts=(TakesScreenshot) driver;
		js=(JavascriptExecutor) driver;
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	
	
	}
	
	@AfterClass
	public void TearDown()
	{
//		driver.quit();
	}

}
