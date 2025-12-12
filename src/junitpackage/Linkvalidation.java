package junitpackage;

import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;

import org.junit.Test;

public class Linkvalidation {

	 String a="https://www.google.com/";
	
	 @Test
	 public void linktest() throws Exception {
		 URI ob=new URI(a);
		 URL b=ob.toURL();
		 HttpURLConnection con=(HttpURLConnection)b.openConnection();
		 
		 int re=con.getResponseCode();
		 System.out.println("Response code"+re);
				 
	 }
}
