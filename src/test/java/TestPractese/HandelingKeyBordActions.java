package TestPractese;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandelingKeyBordActions {
public static void main(String[] args) throws AWTException {
	WebDriver driver= new ChromeDriver();
	driver.get("https://github.com/");
	Robot r = new Robot(); 
	for(int i=0;i<=3;i++) {
		r.keyPress(KeyEvent.VK_PAGE_DOWN);
		r.keyRelease(KeyEvent.VK_PAGE_DOWN);
	}
}
}
