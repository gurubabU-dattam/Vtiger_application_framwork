package Objectrepo_pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utility.Seleneamutility;

/**
 * 
 */
/**
 * 
 */
public class Homepage {
	/**
	 *find out the xpath
	 */
	@FindBy(xpath="//td[@class='tabUnSelected']/a[text()=\"Leads\"]")
	private WebElement Leadsmenu;
	@FindBy(xpath="//td[@class='tabUnSelected']/a[text()=\"Organizations\"]")
	private WebElement Organizationmenu;
	@FindBy(xpath="//img[@src='themes/softed/images/user.PNG']")
	private WebElement Accountsicon;
	@FindBy(xpath="//a[text()='Sign Out']")
	private WebElement SignOutoption;
	/**
	 * Inshilasition
	 */

	public  Homepage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	public WebElement getLeadsmenu() {
		return Leadsmenu;
	}
	public WebElement getOrganizationmenu() {
		return Organizationmenu;
	}
	public WebElement getAccountsicon() {
		return Accountsicon;
	}
	public WebElement getSignOutoption() {
		return SignOutoption;
	}


	public void clickonoragnactionment() {
		getOrganizationmenu().click();
	}
	public void clickonLeadsmenu() {
		getLeadsmenu().click();
	}
	public void SigionoutOption(WebDriver driver ) {
		Seleneamutility sel	=new Seleneamutility();
		sel.mouseHover(driver, Accountsicon);
		sel.clickAction(driver, SignOutoption);
	}

}
