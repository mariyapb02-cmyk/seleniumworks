package testNGpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import junit.framework.Assert;

public class Practiceautomation {

	ChromeDriver driver;
	@BeforeTest
	public void setup() {
		
		driver=new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
	}
	@Test
	public void login() {
		
		driver.findElement(By.xpath("//*[@id=\"username\"]")).sendKeys("student");
		driver.findElement(By.xpath("//*[@id=\"password\"] ")).sendKeys("Password123");
		driver.findElement(By.xpath("//*[@id=\"submit\"] ")).click();
		
		String expurl="https://practicetestautomation.com/logged-in-successfully/";
		String actualurl=driver.getCurrentUrl();
		
		if(expurl.equals(actualurl))
		{
			System.out.println("login success");
		}
		else
		{
			System.out.println("unsuccesslogin success");
		}
		
		Assert.assertEquals(expurl,actualurl);
		System.out.println("login passed");
	}
}
