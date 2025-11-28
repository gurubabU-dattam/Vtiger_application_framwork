package TestPractese;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;

public class TackScreenShot {
public static void main(String[] args) throws IOException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://github.com/");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	TakesScreenshot src=(TakesScreenshot)driver;
   File raw=  src.getScreenshotAs(OutputType.FILE);
   File desc= new File(".//src//test//resources//ScreenShorts");
   Files.copy(raw, desc);
	
}
}
