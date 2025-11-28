package allSenarios;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AcesstheFacebook {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.get("https://www.facebook.com");
	WebElement ele=driver.findElement(By.xpath(""));
	ele.sendKeys("gurubabudattam@gmail.com");
	driver.navigate().refresh();
}
}
