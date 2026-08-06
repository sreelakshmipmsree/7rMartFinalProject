package testscripts;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.HomePage;
import pages.LoginPage;
import utilities.ExcelUtility;

public class LoginTest extends Base {
	HomePage homepage;
	@Test(retryAnalyzer=retry.Retry.class,description="verifying valid credentials",groups= {"regression"})
	public void verifyValidCredentials()throws IOException {
		String username=ExcelUtility.readStringData(0, 0, "loginpage");
		String password=ExcelUtility.readStringData(0, 1, "loginpage");
		LoginPage loginpage=new LoginPage(driver);	
		loginpage.enterUsername(username).enterPassword(password);
		//loginpage.enterPassword(password);
		homepage=loginpage.clickOnLoginButton();
		boolean showhome=loginpage.isHomeDisplayed();
		Assert.assertTrue(showhome);
	}
	@Test(description="verifying valid id with invalid password")
	public void verifyValidIdInvalidPwd()throws IOException {
		String username=ExcelUtility.readStringData(1, 0, "loginpage");
		String password=ExcelUtility.readStringData(1, 1, "loginpage");
		LoginPage loginpage=new LoginPage(driver);	
		loginpage.enterUsername(username).enterPassword(password);
		//loginpage.enterPassword(password);
		homepage=loginpage.clickOnLoginButton();
	}
	@Test(description="verifying invalid id and invalid password")
	public void verifyInvalidIdValidPwd()throws IOException {
		String username=ExcelUtility.readStringData(2, 0, "loginpage");
		String password=ExcelUtility.readStringData(2, 1, "loginpage");
		LoginPage loginpage=new LoginPage(driver);	
		loginpage.enterUsername(username).enterPassword(password);
		//loginpage.enterPassword(password);
		homepage=loginpage.clickOnLoginButton();
	}
	@Test(description="verifying invalid credentials")
	public void verifyInvalidCredentials()throws IOException {
		String username=ExcelUtility.readStringData(3, 0, "loginpage");
		String password=ExcelUtility.readStringData(3, 1, "loginpage");
		LoginPage loginpage=new LoginPage(driver);	
		loginpage.enterUsername(username).enterPassword(password);
		//loginpage.enterPassword(password);
		homepage=loginpage.clickOnLoginButton();
	}

}
