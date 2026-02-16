package ParaBank.utilities;

import java.io.*;
import java.util.Properties;



public class ReadConfig {
	
	Properties pro;
	public ReadConfig() {
	
		File src=new File("./Configurations/config.properties");
		try{	
			FileInputStream fis=new FileInputStream(src);
	 pro=new Properties();
	pro.load(fis);
	
	}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
		}
	
	
	public String GetAppUrl()
	{
		String url=pro.getProperty("baseUrl");
		return url;
	}
	
	public String username()
	{
		String username=pro.getProperty("username");
		return username;
	}
	
	public String password()
	{
		String password=pro.getProperty("Password");
		return password;
	}
}
