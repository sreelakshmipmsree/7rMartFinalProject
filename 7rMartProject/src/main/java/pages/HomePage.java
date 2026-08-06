package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	@FindBy(css="a.nav-link[data-toggle='dropdown']")WebElement adminmenu;
	@FindBy(xpath="//a[@class=\"dropdown-item\"][2]")WebElement logoutbtn;
	@FindBy(xpath="//button[text()='Sign In']")WebElement signinbtn ;
	
	@FindBy(xpath="//a[contains(@href,'list-news')]")WebElement Managenewsmoreinfonews;
	@FindBy(xpath="//a[contains(@href,'list-contact') and @class='small-box-footer']") WebElement managecontactinfo;
	@FindBy(xpath="//a[contains(@href,'list-footertext') and @class='small-box-footer']")WebElement footertextinfo;
	@FindBy(xpath="//a[contains(@href,'list-admin') and @class='small-box-footer']")WebElement adminusersinfo;
	
	public WebDriver driver;
	
	public HomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public ManageNewsPage ManagenewsmoreinfonewsmoreInfoNews() {
		Managenewsmoreinfonews.click();
		return new ManageNewsPage(driver);		
	}
	public ManageContactPage clickManageContactInfo() {
		managecontactinfo.click();
		return new ManageContactPage(driver);
	}
	public ManageFooterTextPage manageFootertextInfo() {
		footertextinfo.click();
		return new ManageFooterTextPage(driver);
		
	}
	public AdminUsersPage adminUsersInfo() {
		adminusersinfo.click();
		return new AdminUsersPage(driver);
	}
	
	public void adminMenu() {
		adminmenu.click();
	}
	
	public void clickLogout() {
		logoutbtn.click();
	}
	public boolean isSigninButtonEnabled() {
		return signinbtn.isDisplayed();
	}

}
