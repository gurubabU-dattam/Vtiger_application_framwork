package allSenarios;
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.chrome.ChromeOptions;
	import org.openqa.selenium.support.ui.WebDriverWait;
	import org.openqa.selenium.support.ui.ExpectedConditions;
	import java.time.Duration;
	import java.util.List;

	public class GoogleSearchSuggestions {
		
	    public static void main(String[] args) throws InterruptedException {
	        // 1️⃣ Set Chrome options (optional - disable notifications)
	        ChromeOptions options = new ChromeOptions();
	        options.addArguments("--disable-notifications");
	        WebDriver driver = new ChromeDriver(options);

	        // 2️⃣ Open Google
	        driver.get("https://www.google.com");
	        driver.manage().window().maximize();

	        // 3️⃣ Locate search box and type value
	        WebElement searchBox = driver.findElement(By.name("q"));
	        searchBox.sendKeys("selenium tutorial");

	        // 4️⃣ Wait for suggestions to appear
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
	                By.xpath("//ul[@role='listbox']//li//div[@role='option']//span")
	        ));

	        // 5️⃣ Get all suggestions
	        List<WebElement> suggestions = driver.findElements(
	                By.xpath("//ul[@role='listbox']//li//div[@role='option']//span")
	        );

	        System.out.println("Total Suggestions: " + suggestions.size());
	        for (WebElement suggestion : suggestions) {
	            System.out.println(suggestion.getText());
	        }

	        // 6️⃣ Click the last suggestion
	        if (!suggestions.isEmpty()) {
	            suggestions.get(suggestions.size() - 1).click();
	        }

	        // 7️⃣ Optional: Wait a few seconds and close
	        Thread.sleep(3000);
	        driver.quit();
	    }
	}


