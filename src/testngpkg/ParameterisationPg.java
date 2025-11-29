package testngpkg;


import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParameterisationPg {
	@Test
	@Parameters("username")
	public void testMethod(String uname) {
		System.out.println("value=" +uname);
	}

}
