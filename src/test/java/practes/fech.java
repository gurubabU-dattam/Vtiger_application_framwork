package practes;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class fech {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.amazon.in/");
	Thread.sleep(2000);
	List <WebElement> ele=driver.findElements(By.xpath("//div[@class=\"nav-div\"]"));
	for(WebElement e:ele) {
		System.out.println(e.getText());
	}
}
}
