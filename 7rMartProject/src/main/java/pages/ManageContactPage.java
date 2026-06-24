package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ManageContactPage {
	
	@FindBy(xpath="//a[contains(@href,'list-contact') and @class='small-box-footer']") WebElement managecontactinfo;
	@FindBy(xpath="//a[contains(@href,'edit=1') and @role='button']")WebElement actionbtn;
	@FindBy(xpath="//textarea[@name='address']")WebElement address;
	@FindBy(xpath="//textarea[@name='del_time']")WebElement deliverytime;
	@FindBy(xpath="//button[@name='Update']")WebElement update;
	public WebDriver driver;
	
	public ManageContactPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void clickManageContactInfo() {
		managecontactinfo.click();
	}	
	public void clickAction() {
		actionbtn.click();
	}
	public void enterAddress(String addressline) {
		address.clear();
		address.sendKeys(addressline);
	}
	public void enterDeliveryTime(String dlvrytime) {
		deliverytime.clear();
		deliverytime.sendKeys(dlvrytime);
	}
	public void clickUpdate() {
		update.click();
	}
}
