package testscripts;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.AdminUsersPage;
import pages.HomePage;
import pages.LoginPage;
import utilities.ExcelUtility;

public class AdminUsersTest extends Base{
	HomePage homepage;
	AdminUsersPage adminusers;
	
	@Test(description="Verifying admin users page with adding valid data")
	public void verifyAdminUsers() throws IOException {
		String username=ExcelUtility.readStringData(0, 0, "loginpage");
		String password=ExcelUtility.readStringData(0, 1, "loginpage");
		LoginPage loginpage=new LoginPage(driver);	
		loginpage.enterUsername(username);
		loginpage.enterPassword(password);
		loginpage.clickOnLoginButton();
		
		//AdminUsersPage adminusers=new AdminUsersPage(driver);
		//adminusers.adminUsersInfo();
		adminusers=homepage.adminUsersInfo();
		adminusers.clickNewBtn();
		String user=ExcelUtility.readStringData(0, 0, "adminusers");
		String pwd=ExcelUtility.readStringData(0, 1, "adminusers");
		adminusers.enterUsername(user).enterPassword(pwd).clickDropdown().clickSaveBtn();
		//adminusers.enterPassword(pwd);
		//adminusers.clickDropdown();
		//adminusers.clickSaveBtn();
		boolean alertmsg=adminusers.isAlertDisplayed();
		Assert.assertTrue(alertmsg);
	}

}
