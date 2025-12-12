package testNGpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class parameteriztn2 {
      
	ChromeDriver driver;
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
	}
	
	@Parameters({"username","password"})
	@Test
	public void login(String username,String password) {
		
		System.out.println(username);
		System.out.println(password);
		
		WebElement email=driver.findElement(By.id("email"));
		email.sendKeys(username);
		
		WebElement pass=driver.findElement(By.id("pass"));
		pass.sendKeys(password);
		
		WebElement lgn=driver.findElement(By.name("login"));
		lgn.click();
	}
	@AfterTest
	public void teardown() {
		driver.quit();
	}
}
