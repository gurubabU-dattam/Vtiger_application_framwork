package TestPractese;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandelingAlertPopup {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	Alert a=driver.switchTo().alert();
	a.accept();
	a.dismiss();
	a.getText();
	a.sendKeys(null);
}
}
