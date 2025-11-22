package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTests extends BaseTest {
	@Test
	public void testValidlogin() {
		LoginPage loginpage =new LoginPage(driver);
		loginpage.enterUsername("admin@yourstore.com");
		loginpage.enterpassword("admin");
		loginpage.clicklogin();
		
		
	}

}
