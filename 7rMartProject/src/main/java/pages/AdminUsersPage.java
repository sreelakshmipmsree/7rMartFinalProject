package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.PageUtility;

public class AdminUsersPage {
	
	@FindBy(xpath="//a[contains(@href,'list-admin') and @class='small-box-footer']")WebElement adminusersinfo;
	@FindBy(xpath="//a[@onclick='click_button(1)']")WebElement newbtn;
	@FindBy(xpath="//input[@name='username']") WebElement username;
	@FindBy(xpath="//input[@id=\"password\"]") WebElement password;
	@FindBy(xpath="//select[@name='user_type']")WebElement usertype;
	@FindBy(xpath="//button[@name='Create']")WebElement savebtn;
	@FindBy(xpath="//div[contains(@class,' alert-dismissible')]")WebElement alermsg;
	public WebDriver driver;
	public AdminUsersPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	public void adminUsersInfo() {
		adminusersinfo.click();
	}
	public void clickNewBtn() {
		newbtn.click();
	}
	public void enterUsername(String user) {
		username.sendKeys(user);
	}
	public void enterPassword(String pwd) {
		password.sendKeys(pwd);
	}
	public void clickDropdown() {
		PageUtility drop=new PageUtility();
		drop.dropdownValue(usertype, "staff");
	}
	public void clickSaveBtn() {
		savebtn.click();
	}
	
	public boolean isAlertDisplayed() {
		return alermsg.isDisplayed();
	}

}
