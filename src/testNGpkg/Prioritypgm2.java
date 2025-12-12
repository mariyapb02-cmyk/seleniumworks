package testNGpkg;

import org.testng.annotations.Test;

public class Prioritypgm2 {
	 @Test(priority=3)
	   public void abc() {
		   System.out.println("abc mthd");
	   }
	   
	   @Test(priority=1)
	   public void xyz() {
		   System.out.println("xyz mthd");
	   }
	   
	   @Test(priority=2)
	   public void lmn() {
		   System.out.println("lmn mthd");
	   }
	}


