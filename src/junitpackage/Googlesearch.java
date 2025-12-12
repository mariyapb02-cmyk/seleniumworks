package junitpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.junit.Test;
import org.junit.Before;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Googlesearch {
	ChromeDriver driver;//global decltn of obj.
	@Before
	public void setup() {
	    driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();//to make browsr window maximized
	}
    @Test
    public void search() {
     WebElement search = driver.findElement(By.name("q"));
        
        
        search.sendKeys("mobiles",Keys.ENTER);
    }
}
