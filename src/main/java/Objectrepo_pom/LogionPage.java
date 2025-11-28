package Objectrepo_pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LogionPage {
	//locate the web elements
@FindBy(xpath="//input[@name=\"user_name\"]")
private WebElement usernameTextfeald;
@FindBy(xpath="//input[@name=\"user_password\"]")
private WebElement paswordTextfeald;
@FindBy(xpath="//input[@type=\"submit\"]")
private WebElement clickbutton;

//insilising the web elsement
public LogionPage(WebDriver driver) {
	PageFactory.initElements(driver,this);

}
//insilise the getter and setters
public WebElement getUsernameTextfeald() {
	return usernameTextfeald;
}

public WebElement getPaswordTextfeald() {
	return paswordTextfeald;
}

public WebElement getClickbutton() {
	return clickbutton;
}
//utility of the webelement
public LogionPage(String us,String pas) {
	usernameTextfeald.sendKeys(us);
	 paswordTextfeald.sendKeys(pas);
	 clickbutton.click();
	 
	
}

}
