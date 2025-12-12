package testNGpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Actionsguru99 {

	ChromeDriver driver;
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
	    driver.manage().window();
	
	}
	@Test
	public void test() throws InterruptedException {
		WebElement right=driver.findElement(By.xpath("//*[@id=\"authentication\"]/span"));
		Actions act=new Actions(driver);
		act.contextClick(right);
		act.perform();
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//*[@id=\"authentication\"]/ul/li[1]/span")).click();
		driver.switchTo().alert().accept();
		Thread.sleep(3000);
		
		WebElement d=driver.findElement(By.xpath("//*[@id=\"authentication\"]/button"));
		act.doubleClick(d).perform();
		Thread.sleep(3000);
		
		driver.switchTo().alert().accept();
		
		
		
		
	}
}
