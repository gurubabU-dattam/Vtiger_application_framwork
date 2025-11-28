
package testapplication;
import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Objectrepo_pom.LogionPage;
import utility.PropertiesUtility;

public class PerfomeLogion {

	public static void main(String[] args) throws IOException {

		PropertiesUtility prop = new PropertiesUtility();
		String url = prop.getFromproperties("url");
		String user = prop.getFromproperties("username");
		String pas  = prop.getFromproperties("pasword");

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);

		LogionPage log = new LogionPage(driver);
		log.getPaswordTextfeald().sendKeys(pas);
		log.getUsernameTextfeald().sendKeys(user);
		log.getClickbutton().click();
	}
}


