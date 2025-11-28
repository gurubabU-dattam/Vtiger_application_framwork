package TestPractese;

import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploadUsingInputTag {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	StringSelection path =new StringSelection("");
	Toolkit.getDefaultToolkit().getSystemClipboard().setContents(path, path);
}
}
