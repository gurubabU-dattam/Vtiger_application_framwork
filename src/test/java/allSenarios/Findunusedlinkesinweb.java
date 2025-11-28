package allSenarios;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Findunusedlinkesinweb{
public static void main(String[] args) throws IOException {
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.facebook.com/");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	List<WebElement>ele=driver.findElements(By.tagName("a"));
	for(WebElement el:ele) {
		String url=el.getAttribute("href");
		if(!url.isEmpty()&&!url.equals(null)) {
			URL u= new URL(url);
			HttpURLConnection c=(HttpURLConnection)u.openConnection();
			c.setConnectTimeout(500);
			c.connect();
			if(c.getResponseCode()>=400) {
				System.out.println("the link brocken "+el.getText());
			}
		}
	}
}

}
