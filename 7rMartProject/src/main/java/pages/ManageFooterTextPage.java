package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ManageFooterTextPage {
	
	//@FindBy(xpath="//a[contains(@href,'list-footertext') and @class='small-box-footer']")WebElement footertextinfo;
	@FindBy(xpath="//a[contains(@href,'edit=1') and @role='button']")WebElement firstactionbtn;
	@FindBy(xpath="//textarea[@id='content']")WebElement address;
	@FindBy(xpath="//input[@name='email']")WebElement email;
	@FindBy(xpath="//input[@name='phone']")WebElement phone;
	@FindBy(xpath="//button[@name='Update']")WebElement updatebtn;
	@FindBy(xpath="//div[contains(@class,' alert-dismissible')]")WebElement alertmsg;
	
	public WebDriver driver;
	
	public ManageFooterTextPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	/*public ManageFooterTextPage manageFootertextInfo() {
		footertextinfo.click();
		return this;
		
	}*/
	public ManageFooterTextPage clickFirstAction() {
		firstactionbtn.click();
		return this;
	}
	public ManageFooterTextPage enterAddress(String adressdata) {
		address.clear();
		address.sendKeys(adressdata);
		return this;
	}  
	public ManageFooterTextPage enterEmail(String emaildata) {
		email.clear();
		email.sendKeys(emaildata);
		return this;
	}
	public ManageFooterTextPage enterPhone(String phonenum) {
		phone.clear();
		phone.sendKeys(phonenum);
		return this;
	}
	public ManageFooterTextPage updateButton() {
		updatebtn.click();
		return this;
	}
	public boolean isAlertDisplayed() {
		return alertmsg.isDisplayed();
	}

}
