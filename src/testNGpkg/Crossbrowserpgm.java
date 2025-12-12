package testNGpkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Crossbrowserpgm {

	    WebDriver driver;
	    
	    @Parameters("browser")
	    @BeforeTest
	    public void setup(String browser)
	    {
	    	
	    	if(browser.equalsIgnoreCase("chrome"))
	    	{
	    		driver=new ChromeDriver();
	    		System.out.println("chrome loaded success");
	    	}
	    	
	    	else if(browser.equalsIgnoreCase("Firefox")) {
	    		
	    		driver=new FirefoxDriver();
	    		System.out.println("Firefox loaded success");
	    	}
	    	
	    	else
	    	{
	    		
	    		driver=new InternetExplorerDriver();
	    		System.out.println("explorer loaded success");
	    	}
	    }
	    
	    @Test
	    public void dis() throws Exception{
	    	
	    	driver.get("https://www.facebook.com/");
	    	driver.manage().window().maximize();
	    	Thread.sleep(2000);
	    }
	    
	    @AfterTest
	    public void teardown() {
	    	
	    	driver.quit();
	    }
	    
}
