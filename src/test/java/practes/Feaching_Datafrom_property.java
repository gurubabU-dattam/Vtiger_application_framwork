package practes;
import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Feaching_Datafrom_property {
public static void main(String[] args) throws Exception {
	        FileInputStream file = new FileInputStream("C:\\Users\\gurub\\OneDrive\\Desktop\\TestExample\\testData.properties");
	        Properties pro = new Properties();
	        pro.load(file);
	    	String value =pro.getProperty("url");
	    	String name=pro.getProperty("username");
	    	String pas=pro.getProperty("pasword");
	    	System.out.println(value);
	    	System.out.println(name);
	    	System.out.println(pas);
	    	WebDriver driver = new ChromeDriver();
	    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	    	driver.get(value);
	    	driver.manage().window().maximize();
	    	driver.findElement(By.xpath("//input[@name=\"username\"]")).sendKeys(name);
	    	driver.findElement(By.xpath("//input[@name=\"password\"]")).sendKeys(pas);	
}
}
