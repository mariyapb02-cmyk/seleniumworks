package junitpackage;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Fblogin2 {

	      ChromeDriver driver;
	      @Before
	      public void setup() {
	    	  driver=new ChromeDriver();
	    	  driver.get("https://www.facebook.com/");
	    	  driver.manage().window().maximize();	      
             }
@Test
public void login() {
	
	
	
	WebElement email=driver.findElement(By.id("email"));
	email.sendKeys("abc@gmail.com");
	
	WebElement pass=driver.findElement(By.id("pass"));
	pass.sendKeys("abc123");
	
	WebElement loginbtn=driver.findElement(By.name("login"));
	loginbtn.click();
}
}

