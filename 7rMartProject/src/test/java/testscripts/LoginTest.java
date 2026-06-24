package testscripts;

import java.io.IOException;

import org.testng.annotations.Test;

import pages.LoginPage;
import utilities.ExcelUtility;

public class LoginTest extends Base {
	
	@Test(retryAnalyzer=retry.Retry.class,description="verifying valid credentials",groups= {"regression"})
	public void verifyValidCredentials()throws IOException {
		String username=ExcelUtility.readStringData(0, 0, "loginpage");
		String password=ExcelUtility.readStringData(0, 1, "loginpage");
		LoginPage loginpage=new LoginPage(driver);	
		loginpage.enterUsername(username);
		loginpage.enterPassword(password);
		loginpage.clickOnLoginButton();
	}

}
