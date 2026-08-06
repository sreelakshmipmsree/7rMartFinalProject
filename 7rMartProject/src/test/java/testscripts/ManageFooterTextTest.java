package testscripts;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.HomePage;
import pages.LoginPage;
import pages.ManageFooterTextPage;
import utilities.ExcelUtility;

public class ManageFooterTextTest extends Base {
	HomePage homepage;
	ManageFooterTextPage footerpage;
	@Test(description="Verifying foottext page with valid datat")
	public void manageFooterText() throws IOException {
		String username=ExcelUtility.readStringData(0, 0, "loginpage");
		String password=ExcelUtility.readStringData(0, 1, "loginpage");
		LoginPage loginpage=new LoginPage(driver);	
		loginpage.enterUsername(username);
		loginpage.enterPassword(password);
		loginpage.clickOnLoginButton();
		
		ManageFooterTextPage footerpage=new ManageFooterTextPage(driver);
		footerpage=homepage.manageFootertextInfo();
		footerpage.clickFirstAction();
		String adressdata=ExcelUtility.readStringData(0, 0, "managefooter");
		String emaildata=ExcelUtility.readStringData(0, 1, "managefooter");
		String phonenum=ExcelUtility.readStringData(0, 2, "managefooter");
		footerpage.enterAddress(adressdata).enterEmail(emaildata).enterPhone(phonenum).updateButton();
		//footerpage.enterEmail(emaildata);
		//footerpage.enterPhone(phonenum);
		//footerpage.updateButton();
		boolean alertmsg=footerpage.isAlertDisplayed();
		Assert.assertTrue(alertmsg);
	}

}
