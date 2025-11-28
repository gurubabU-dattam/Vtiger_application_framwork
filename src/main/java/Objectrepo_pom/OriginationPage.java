package Objectrepo_pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OriginationPage {
	/**
	 * This is oragenation page pom class
	 * @author gurubabu
	 * @virction 05-11-2025
	 */
@FindBy(xpath="//img[@title='Create Organization...']")
private WebElement createoriganation;

public OriginationPage(WebDriver driver) {
	PageFactory.initElements(driver,this);
}

public WebElement getCreateoriganation() {
	return createoriganation;
}
public void ClickOriginationPage() {
	getCreateoriganation().click();
}
}

