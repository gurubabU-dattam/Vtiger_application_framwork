package TestPractese;

import java.text.SimpleDateFormat;
import java.util.Calendar;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandelingCalenderPopup {
public static void main(String[] args) {
//	WebDriver driver = new ChromeDriver();
//	driver.get("");
	Calendar cl =Calendar.getInstance();
	 cl.add(Calendar.DATE, 1);
	SimpleDateFormat f =new SimpleDateFormat("dd-MM-yyyy");
	String date=f.format(cl.getTime());
	System.out.println(date);
	
}
}