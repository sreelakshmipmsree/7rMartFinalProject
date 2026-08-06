package testscripts;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.HomePage;
import pages.LoginPage;
import pages.ManageNewsPage;
import utilities.ExcelUtility;

public class ManageNewsTest extends Base {
	HomePage homepage;
	ManageNewsPage managenews;
	@Test(description="verifying manage news page with valid data")
	public void verifyManageNews() throws IOException {
		String username=ExcelUtility.readStringData(0, 0, "loginpage");
		String password=ExcelUtility.readStringData(0, 1, "loginpage");
		LoginPage loginpage=new LoginPage(driver);	
		loginpage.enterUsername(username).enterPassword(password);
		//loginpage.enterPassword(password);
		homepage=loginpage.clickOnLoginButton();
		
		//ManageNewsPage managenews=new ManageNewsPage(driver);
		managenews=homepage.ManagenewsmoreinfonewsmoreInfoNews();
		managenews.newButtonClick();
		String textdata=ExcelUtility.readStringData(0, 0, "managenews");
		managenews.textAreaContent(textdata);
		managenews.saveNewsbutton();
		boolean alertmessage=managenews.isAlertDisplayed();
		Assert.assertTrue(alertmessage);
	}
	

}
