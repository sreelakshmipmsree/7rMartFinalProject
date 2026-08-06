package testscripts;

import java.awt.AWTException;
import java.io.IOException;

import org.testng.annotations.Test;

import pages.LoginPage;
import pages.ManageCategoryPage;
import utilities.ExcelUtility;

public class ManageCategoryTest extends Base  {
	@Test
	public void manageCategory() throws IOException, AWTException {
		String username=ExcelUtility.readStringData(0, 0, "loginpage");
		String password=ExcelUtility.readStringData(0, 1, "loginpage");
		LoginPage loginpage=new LoginPage(driver);	
		loginpage.enterUsername(username);
		loginpage.enterPassword(password);
		loginpage.clickOnLoginButton();
		
		ManageCategoryPage mcp=new ManageCategoryPage(driver);
		mcp.clickMCMoreinfo();
		mcp.clickNew();
		mcp.category();
		mcp.clickDiscount();
		mcp.fileUpload();
		mcp.clickSave();
		
		
	}
	
	

}
