package junitpackage;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Logoisdisplayed {

	  ChromeDriver driver;
	  
	  @Before
	  public void setup()
	  {
		  driver=new ChromeDriver();
		  driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		  driver.manage().window().maximize();
	  }
	  @Test
	  public void logomethod() throws InterruptedException {
		  
		  WebElement logo=driver.findElement(By.xpath("//img[@title='Rediffmail']"));
		  Thread.sleep(2000);
		  boolean a=logo.isDisplayed();
		  
		  System.out.println("logo is displayed"+a);
	  }
	  
	  @Test
	  public void radiobtn() {
		  WebElement radio=driver.findElement(By.xpath("//input[@value='f']"));
		  
		  radio.click();
		  boolean b=radio.isSelected();
		  System.out.println("Radio button is selected"+b);
	  }
	  
	  @Test
	  public void checkbox() throws InterruptedException {
		  WebElement checkbox=driver.findElement(By.xpath("//input[@class='nomargin']"));
		  Thread.sleep(2000);
		  checkbox.click();
		  
		  boolean c=checkbox.isSelected();
		  System.out.println("checkbox is selected"+c);
	  }
	  @Test
	  public void dropdn() throws InterruptedException {
		  WebElement day=driver.findElement(By.xpath("//*[contains(@name,'DOB_Day')]"));
		  Select ob=new Select(day);
		  Thread.sleep(2000);
		  ob.selectByValue("02");
		  
		  WebElement month=driver.findElement(By.xpath("//*[contains(@name,'DOB_Month')]"));
		  Select ob1=new Select(month);
		  Thread.sleep(2000);
		  ob1.selectByVisibleText("FEB");
		  
		  WebElement yr=driver.findElement(By.xpath("//*[contains(@name,'DOB_Year')]"));
		  Select ob2=new Select(yr);
		  Thread.sleep(2000);
		  ob2.selectByIndex(1);
		  
		  
	  }
	  
	  @After
	  public void closemthd()
	  {
		  driver.quit();
	  }
	  
}
