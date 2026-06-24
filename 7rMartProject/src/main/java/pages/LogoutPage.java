package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LogoutPage {
	
	@FindBy(css="a.nav-link[data-toggle='dropdown']")WebElement adminmenu;
	@FindBy(xpath="//a[@class=\"dropdown-item\"][2]")WebElement logoutbtn;
	@FindBy(xpath="//button[text()='Sign In']")WebElement signinbtn ;
	
	public WebDriver driver;
	
	public LogoutPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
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
