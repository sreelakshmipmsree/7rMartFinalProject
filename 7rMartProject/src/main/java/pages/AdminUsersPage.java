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

	/*public void adminUsersInfo() {
		adminusersinfo.click();
	}*/
	public AdminUsersPage clickNewBtn() {
		newbtn.click();
		return this;
	}
	public AdminUsersPage enterUsername(String user) {
		username.sendKeys(user);
		return this;
	}
	public AdminUsersPage enterPassword(String pwd) {
		password.sendKeys(pwd);
		return this;
	}
	public AdminUsersPage clickDropdown() {
		PageUtility drop=new PageUtility();
		drop.dropdownValue(usertype, "staff");
		return this;
	}
	public AdminUsersPage clickSaveBtn() {
		savebtn.click();
		return this;
	}
	
	public boolean isAlertDisplayed() {
		return alermsg.isDisplayed();
	}

}
