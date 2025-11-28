package TestPractese;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Handeling_mouseActions {
public static void main(String[] args) {
	WebDriver driver =new ChromeDriver();
	driver.get("");
	Actions a=new Actions(driver);
	a.contextClick().perform();
	a.click().perform();
	a.dragAndDrop(null, null);
}
}
