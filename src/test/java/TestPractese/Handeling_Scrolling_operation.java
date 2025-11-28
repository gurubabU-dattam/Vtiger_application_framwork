package TestPractese;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Handeling_Scrolling_operation {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.get("");
	  JavascriptExecutor js = (JavascriptExecutor) driver;
	  js.executeScript("Window.scrollBy(0,500);");
	  
	
	
}
}
