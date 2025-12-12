package junitpackage;


import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alertpgm {
    ChromeDriver driver;

    @Before
    public void setup() {
        driver = new ChromeDriver();
       
        driver.get("///C:/Users/LENOVO/Desktop/alert.html");
        driver.manage().window().maximize();
    }

    @Test
    public void testForm() throws InterruptedException  {
       
       driver.findElement(By.xpath("/html/body/input[1]")).click();
       
       Alert a=driver.switchTo().alert();
       Thread.sleep(2000);//for keeping alert box appears on screen sometime(2000ms=2 sec)
       
       String text=a.getText();
       System.out.println("alert text="+text);
       a.accept();
       
      
       
       driver.findElement(By.xpath("/html/body/input[2]")).sendKeys("abc");
       driver.findElement(By.xpath("/html/body/input[3]")).sendKeys("abc");
       driver.findElement(By.xpath("/html/body/input[4]")).sendKeys("abc");
    }

}