package junitpackage;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class Junit_example {
	ChromeDriver driver;//global decltn of obj.
	@Before
	public void setup() {
	    driver=new ChromeDriver();
		driver.get("https://www.google.com/");
	}
	@Test
	public void title() {
		
		String exp_title="Google";
		String act_title=driver.getTitle();
		if(exp_title.equals(act_title)) {
			System.out.println("success");
		}
		else
		{
			System.out.println("unsuccess");
		}
	}
	
}
