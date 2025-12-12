package junitpackage;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon{
    ChromeDriver driver;

    @Before
    public void setup() {
        driver = new ChromeDriver();
        driver.get("https://www.amazon.in/");
        driver.manage().window().maximize();
    }

    @Test
    public void amazonAutomation() {
       
        WebElement searchBox = driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
        searchBox.sendKeys("mobiles");

        
        WebElement searchIcon = driver.findElement(By.xpath("//input[@id='nav-search-submit-button']"));
        searchIcon.click();

        
        WebElement menu = driver.findElement(By.xpath("(//div[@id='nav-xshop']//a)[1]"));
        menu.click();

        
        driver.get("https://www.amazon.in/s?k=mobiles");

       
        WebElement product = driver.findElement(By.xpath("(//div[@data-component-type='s-search-result']//h2/a)[1]"));
        product.click();

        
        WebElement addToCart = driver.findElement(By.xpath("//input[@id='add-to-cart-button']"));
        addToCart.click();

        
        WebElement cartIcon = driver.findElement(By.xpath("//a[@id='nav-cart']"));
        cartIcon.click();

       
        WebElement signIn = driver.findElement(By.xpath("//a[@id='nav-link-accountList']"));
        signIn.click();
    }
}
