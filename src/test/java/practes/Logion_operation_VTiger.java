package practes;

	import java.io.IOException;
	import java.time.Duration;
    import java.util.ArrayList;
    import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;

import utility.ExcelUtelity;
import utility.PropertiesUtility;
	public class Logion_operation_VTiger {
	public static void main(String[] args) throws IOException {
		//fetch the data from property files
		PropertiesUtility  prop = new PropertiesUtility();
		String ur=prop.getFromproperties("url");
		String name=prop.getFromproperties("username");
		String pas=prop.getFromproperties("pasword");
		//Login operation
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(ur);
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@name=\"user_name\"]")).sendKeys(name);
		driver.findElement(By.xpath("//input[@name=\"user_password\"]")).sendKeys(pas);
		driver.findElement(By.xpath("//input[@type=\"submit\"]")).submit();
		
		//Leads filling the data
		ExcelUtelity  exc=	new ExcelUtelity ();
		ArrayList<String> all=exc.getAlldataFromexcl("LEADS", 0, 0);
		  for(String a:all) {
			  System.out.println(a);
		  }
		
		
	}
	}

