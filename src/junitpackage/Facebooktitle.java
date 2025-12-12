package junitpackage;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebooktitle {

	ChromeDriver driver;//global decltn of obj.
	@Before
	public void setup() {
	    driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();//to make browsr window maximized
	}
	@Test
	public void title() {
		
		String exp_title="Facebook – log in or sign up";
		String act_title=driver.getTitle();
		System.out.println(act_title);
		if(exp_title.equals(act_title)) {
			System.out.println("success");
		}
		else
		{
			System.out.println("unsuccess");
		}
	}
	@After
	public void teardown() {
		//driver.quit();
		driver.close();
	}
	
}

