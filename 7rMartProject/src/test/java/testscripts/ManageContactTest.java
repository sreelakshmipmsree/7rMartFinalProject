package testscripts;

import java.io.IOException;

import org.testng.annotations.Test;

import pages.HomePage;
import pages.LoginPage;
import pages.ManageContactPage;
import utilities.ExcelUtility;

public class ManageContactTest extends Base{
	HomePage homepage;
	ManageContactPage managecontact;
	
	@Test(description="Verifying manage contact page with valid data")
	public void manageContact() throws IOException {
		
		String username=ExcelUtility.readStringData(0, 0, "loginpage");
		String password=ExcelUtility.readStringData(0, 1, "loginpage");
		LoginPage loginpage=new LoginPage(driver);	
		loginpage.enterUsername(username);
		loginpage.enterPassword(password);
		loginpage.clickOnLoginButton();
		
		//ManageContactPage managecontact=new ManageContactPage(driver);
		managecontact=homepage.clickManageContactInfo();
		managecontact.clickAction();
		
		String addressline=ExcelUtility.readStringData(0, 0, "managecontact");
		String dlvrytime=ExcelUtility.readStringData(0, 1, "managecontact");
		managecontact.enterAddress(addressline).enterDeliveryTime(dlvrytime).clickUpdate();
		//managecontact.enterDeliveryTime(dlvrytime);
		//managecontact.clickUpdate();
		
	}
	

}
