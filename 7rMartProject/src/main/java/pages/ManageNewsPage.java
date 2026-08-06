package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ManageNewsPage {
	//@FindBy(xpath="//a[contains(@href,'list-news')]")WebElement moreinfonews;
	@FindBy(xpath="//a[@onclick='click_button(1)']")WebElement newbtn;
	@FindBy(xpath="//textarea[@id='news']")WebElement textarea;
	@FindBy(xpath="//button[@name='create']")WebElement savebtn;
	@FindBy(xpath="//div[@class='col-sm-12']")WebElement alert;
	
	
	public WebDriver driver;
	public ManageNewsPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	/*public ManageNewsPage moreInfoNews() {
		moreinfonews.click();
		return this;		
	}*/
	public ManageNewsPage newButtonClick() {
		newbtn.click();
		return this;
	}
	public ManageNewsPage textAreaContent(String textdata) {
		textarea.sendKeys("Lauched new event");
		return this;
	}
	public ManageNewsPage saveNewsbutton() {
		savebtn.click();
		return this;
	}
	
	public boolean isAlertDisplayed() {
		return alert.isDisplayed();
	}

}
