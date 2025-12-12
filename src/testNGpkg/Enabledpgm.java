package testNGpkg;

import org.testng.annotations.Test;

public class Enabledpgm {
	 @Test(priority=3)
	   public void abc() {
		   System.out.println("abc mthd");
	   }
	   
	   @Test(priority=1)
	   public void xyz() {
		   System.out.println("xyz mthd");
	   }
	   
	   @Test(priority=2,enabled=false)
	   public void lmn() {
		   System.out.println("lmn mthd");
	   }
	   
	   @Test(priority=3,invocationCount=3)
	   public void def() {
		   System.out.println("def method");
	   }
}
