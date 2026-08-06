package pages;

import java.awt.AWTException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import constant.Constant;
import utilities.FileUploadUtility;

public class ManageCategoryPage {
	@FindBy(xpath="//a[contains(@href,'list-category') and @class='small-box-footer']")WebElement mcmoreinfo;
	@FindBy(xpath="//a[@onclick='click_button(1)']")WebElement newbtn;
	@FindBy(xpath="//input[@id='category']")WebElement category;
	@FindBy(xpath="//li[@id='134-selectable']")WebElement discount;
	@FindBy(xpath="//input[@name='main_img']")WebElement choosefile;
	@FindBy(xpath="//button[@name='create']")WebElement save;
	public WebDriver driver;
	public ManageCategoryPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public ManageCategoryPage clickMCMoreinfo() {
		mcmoreinfo.click();
		return this;		
	}
	public ManageCategoryPage clickNew() {
		newbtn.click();
		return this;
	}
	public ManageCategoryPage category() {
		category.sendKeys("Fruit");
		return this;
	}
	public ManageCategoryPage clickDiscount() {
		discount.click();
		return this;
	}
	public ManageCategoryPage fileUpload() throws AWTException {
		FileUploadUtility fuu=new FileUploadUtility();
		fuu.fileUploadUsingRobotClass(choosefile, Constant.IMAGEFILE);
		return this;
	}
	public ManageCategoryPage clickSave() {
		save.click();
		return this;
	}

}
