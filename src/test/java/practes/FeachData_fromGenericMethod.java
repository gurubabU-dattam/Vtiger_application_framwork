package practes;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import utility.ExcelUtelity;
import utility.PropertiesUtility;


public class FeachData_fromGenericMethod {
public static void main(String[] args) throws IOException {
	
	PropertiesUtility  prop = new PropertiesUtility();
	String ur=prop.getFromproperties("url");
	String name=prop.getFromproperties("username");
	String pas=prop.getFromproperties("pasword");
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.get(ur);
	driver.manage().window().maximize();
	driver.findElement(By.xpath("//input[@name=\"user_name\"]")).sendKeys(name);
	driver.findElement(By.xpath("//input[@name=\"user_password\"]")).sendKeys(pas);
	driver.findElement(By.xpath("//input[@type=\"submit\"]")).submit();
	
	ExcelUtelity  exc=	new ExcelUtelity ();
	String value =exc.getSingleDataFromexcel("LEADS", 1, 1);
	System.out.println(value);
	
	
}
}
