package utility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.google.common.io.Files;



/**
 * @author gurubabu dattam
 * @version 09-11-2025
 */
public class Seleneamutility {


    public void acessapplication( WebDriver driver,String url) {
        driver.get(url);
    }

    public void windowmaximuse(WebDriver driver) {
        driver.manage().window().maximize();
    }

    public void proviedimplecitWait( WebDriver driver, int time) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(time));
    }

    public void closebrowser(WebDriver driver) {
        driver.close();
    }

    // **************select dropdown*************//

    public void selectDroupdownByVisibiletext(WebElement element,String visibleText){
        new Select(element).selectByVisibleText(visibleText);
    }

    public void selectDropdownByindex(WebElement element,int index){
        new Select(element).selectByIndex(index);
    }

    public void selectDropdownByvalue(WebElement element,String value){
        new Select(element).selectByValue(value);
    }

    // **************Mouse Actions*************//

    public void clickAction(WebDriver driver,WebElement ele) {
        Actions act = new Actions(driver);
        act.click(ele).perform();
    }

    public void RightClick(WebDriver driver,WebElement ele) {
        new Actions(driver).contextClick(ele).perform();
    }

    public void DrageAndDrop(WebDriver driver,WebElement source,WebElement target) {
        new Actions(driver).dragAndDrop(source, target).perform();
    }

    public void DoubleClick(WebDriver driver,WebElement ele) {
        new Actions(driver).doubleClick(ele).perform();
    }

    public void mouseHover(WebDriver driver, WebElement ele) {
        Actions act =new Actions(driver);
        act.moveToElement(ele).perform();
    }

    // ********Screenshot********//

    public String Screnshotwebpage(WebDriver driver, String screenshotname) throws IOException, InterruptedException {
        File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        Thread.sleep(2000);
        File dest = new File(".\\src\\test\\resources\\ScreenShorts\\"+screenshotname+".png");
        Files.copy(src, dest);
        return dest.getAbsolutePath(); //for lisiners class purpus
    }

    public String ScreenshotWebElement(WebElement ele,String screenshotname) throws IOException {
        File src = ele.getScreenshotAs(OutputType.FILE);
        File dest = new File(".\\src\\test\\resources\\ScreenShorts\\"+screenshotname+".png");
        Files.copy(src, dest);
        return dest.getAbsolutePath();
    }

    // Alert
    public void AlertAccept(WebDriver driver) {
        driver.switchTo().alert().accept();
    }

    // frame
    public void SwitchToFrame(WebDriver driver, int index) {
        driver.switchTo().frame(index);
    }
}





