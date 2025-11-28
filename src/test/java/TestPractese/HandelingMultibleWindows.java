package TestPractese;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandelingMultibleWindows {
public static void main(String[] args) {
	WebDriver driver=new ChromeDriver();
	String present=driver.getWindowHandle();
	driver.switchTo().newWindow(WindowType.WINDOW).navigate().back();
	Set<String>all=driver.getWindowHandles();
	for(String s:all) {
		if(!s.equals(present)) {
			driver.switchTo().window(present);
		}
	}
	
}
}
