package utilities;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.WebElement;

public class FileUploadUtility {
	
	public void fileUploadUsingSendKeys(WebElement element, String filepath) {
		element.sendKeys(filepath);
	}
	
	public void fileUploadUsingRobotClass(WebElement element, String filepath) throws AWTException {
		StringSelection s=new StringSelection("\"C:\\Users\\Sreelakshmi\\Downloads\\fruit-platter.jpg\""); //StringSelection class is used to store file path
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(s, null);//copy a file path to clipboard same as ctrl+c
		Robot r=new Robot();//robot class is used to perform keyboard action
		r.delay(2500);
		r.keyPress(KeyEvent.VK_CONTROL); //used to perform keyboard actions
		r.keyPress(KeyEvent.VK_V);
		r.keyRelease(KeyEvent.VK_CONTROL);
		r.keyRelease(KeyEvent.VK_V);
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		
		
	}

}
