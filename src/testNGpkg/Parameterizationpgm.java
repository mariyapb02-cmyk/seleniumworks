package testNGpkg;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameterizationpgm {

	@Parameters("s")
	@Test
	public void Test1(String s) {
		
		System.out.println("Test1 methd");
		System.out.println(s);
	}
}
