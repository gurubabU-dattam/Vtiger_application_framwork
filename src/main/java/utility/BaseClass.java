package utility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;



import Objectrepo_pom.Homepage;
import Objectrepo_pom.LogionPage;


public class BaseClass  {
	public static WebDriver sDriver;
	public ExcelUtelity  Uexcel =new ExcelUtelity ();
	public PropertiesUtility Upro=new PropertiesUtility();
	public WebDriver driver;
	public Seleneamutility Usel=new Seleneamutility();

	@BeforeSuite(alwaysRun=true)
	public void createDatabase() {
		System.out.println("Database connected Scucessfilly");
	}
	@Parameters("browser")
	@BeforeClass(alwaysRun=true)
	public void lanchBrouser(@Optional("chrome") String BROWSER) throws IOException {
		if(BROWSER.equals("chrome")) {
			driver= new ChromeDriver();
		}
		else if(BROWSER.equals("edge")) {
			System.setProperty("Webdriver.edge.driver",".\\src\\main\\resources\\Driver\\msedgedriver.exe");
			driver=new EdgeDriver();
		}
		else if(BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		}
		else {
			driver = new ChromeDriver();
		}
		Usel.windowmaximuse(driver);
		Usel.proviedimplecitWait(driver, 30);
		String URL=Upro.getFromproperties("url");
		driver.get(URL);
		System.out.println("sucess fully lanches");
	}
	
	@BeforeMethod(alwaysRun=true)
	public void logionOPreation() throws IOException {
		LogionPage log =new LogionPage(driver);
		String Uname=Upro.getFromproperties("username");
		String Upass=Upro.getFromproperties("pasword");
		log.getUsernameTextfeald().sendKeys(Uname);
		log.getPaswordTextfeald().sendKeys(Upass);
		log.getClickbutton().click();
		System.out.println("SUCESS FILLY LOGION");

	}
	@AfterMethod(alwaysRun=true)
	public void logOutOPeration() {
		Homepage h=new Homepage(driver);
		h.SigionoutOption(driver);
		System.out.println("SUCESS FULLY SIN OUT");
	}
	@AfterClass(alwaysRun=true)
	public void closeBrowser() {
		Usel.closebrowser(driver);
		System.out.println("SUCESS FULLY CLOSE BROWSER");
	}
	@AfterSuite(alwaysRun=true)
	public void closeDbase() {
		System.out.println("Data base close");
	}


}
