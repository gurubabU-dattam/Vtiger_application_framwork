package TestPractese;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandelingIframes {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get(null);
	driver.switchTo().frame(0);
	driver.switchTo().frame("");
	driver.switchTo().frame("");
	driver.switchTo().defaultContent();// go move for main frame
}
}
