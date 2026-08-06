package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.WaitUtility;

public class LoginPage {

public WebDriver driver;
	
	@FindBy(xpath="//input[@name='username']")WebElement usernamefield;
	@FindBy(xpath="//input[@name='password']")WebElement passwordfield;
	@FindBy(xpath="//button[@type='submit']")WebElement loginbutton;
	@FindBy(xpath="//a[text()='Home']")WebElement Home;
	
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	public LoginPage enterUsername(String username)
	{
		usernamefield.sendKeys(username);
		return this;
		
	}
	
	public LoginPage enterPassword(String password)
	{
		passwordfield.sendKeys(password);
		return this;
	}
	
	public HomePage clickOnLoginButton() {
		//WaitUtility wait=new WaitUtility();
		//wait.waitForElementToBeClickable(driver, loginbutton);
		loginbutton.click();
		return new HomePage(driver);
		
	}
	public boolean isHomeDisplayed() {
		return Home.isDisplayed();
	}
}
