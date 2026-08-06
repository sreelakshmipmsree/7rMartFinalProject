package testscripts;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.HomePage;
import utilities.ExcelUtility;

public class HomeTest extends Base{
	
	@Test(description="verifying valid logout",groups= {"regression"})
	public void verifyLogout() throws IOException {
		String username=ExcelUtility.readStringData(0, 0, "loginpage");
		String password=ExcelUtility.readStringData(0, 1, "loginpage");
		LoginPage loginpage=new LoginPage(driver);	
		loginpage.enterUsername(username);
		loginpage.enterPassword(password);
		loginpage.clickOnLoginButton();
		HomePage logoutpage=new HomePage(driver);
		logoutpage.adminMenu();
		logoutpage.clickLogout();
		boolean signin=logoutpage.isSigninButtonEnabled();
		Assert.assertTrue(signin);
	}

}
