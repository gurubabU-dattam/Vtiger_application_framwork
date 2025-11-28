package Objectrepo_pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LeadsPage {
@FindBy(xpath="//img[@title=\'Create Lead...\']")
WebElement createanewleadicon;

public LeadsPage(WebDriver driver) {
	PageFactory.initElements(driver, this);
}

public WebElement getCreateanewleadicon() {
	return createanewleadicon;
}
/**
 * this is a bussion account to create an account
 */
public void clickoncreateleadicon() {
	 getCreateanewleadicon().click();
}


}


