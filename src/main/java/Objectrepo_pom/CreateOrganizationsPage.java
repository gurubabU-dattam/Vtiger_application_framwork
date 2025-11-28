//package Objectrepo_pom;
//
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.support.PageFactory;
//
//import utility.Seleneamutility;
/**
 * this the createorganizationslogion page pom class
 * @author gurubabu
 * @version 2025-11-05
 */
//public class CreateaOrganizationsLogion {
////@FindBy(xpath="//input[@name=\"accountname\"]")
////private WebElement Originecation;
//	
//@FindBy(xpath="//td[@class=\"dvtCellInfo\"]/input[@name=\"accountname\"]")
//private WebElement originectionname;
//@FindBy(xpath="//input[@name=\"website\"]")
//private WebElement website;
//@FindBy(xpath="//input[@name=\"employees\"]")
//private WebElement employs;
//@FindBy(xpath="//select[@name=\"industry\"]")
//private WebElement industry;
//@FindBy (xpath="//input[@name=\"phone\"]")
//private WebElement phonenumber;
//@FindBy(xpath="//input[@name=\"email1\"]")
//private WebElement email;
//@FindBy(xpath="//input[@name=\"ship_city\"]")
//private WebElement shipingcity;
//@FindBy(xpath="//input[@name=\"ship_state\"]")
//private WebElement shipingstate;
//@FindBy(xpath="//input[@name=\"ship_country\"]")
//private WebElement shipingcountry;
//@FindBy(xpath="//input[@fdprocessedid=\"9vk8d8\"]")
//private WebElement svaebutton;
//
//public CreateaOrganizationsLogion (WebDriver driver) {
//	PageFactory.initElements(driver,this);
//}
//
//public WebElement getOriginectionname() {
//	return originectionname;
//}
//
//public WebElement getWebsite() {
//	return website;
//}
//
//public WebElement getEmploys() {
//	return employs;
//}
//
//public WebElement getIndustry() {
//	return industry;
//}
//
//public WebElement getPhonenumber() {
//	return phonenumber;
//}
//
//public WebElement getEmail() {
//	return email;
//}
//
//public WebElement getShipingcity() {
//	return shipingcity;
//}
//
//public WebElement getShipingstate() {
//	return shipingstate;
//}
//
//public WebElement getShipingcountry() {
//	return shipingcountry;
//}
//public WebElement getsvaebutton() {
//	return svaebutton;
//}
////utilasication
//public CreateaOrganizationsLogion(String orgname,String paswebsite,String noemploys) {
// getOriginectionname().sendKeys(orgname);
// getWebsite().sendKeys(paswebsite);
// getEmploys().sendKeys(noemploys);
//}
//
//public CreateaOrganizationsLogion(WebDriver driver,String orgname ,String paswebsite,String passindustry,String phnumber) {
//	getOriginectionname().sendKeys(orgname);
//	getWebsite().sendKeys(paswebsite);
//	new Seleneamutility(driver).selectDroupdownByVisibiletext(industry,passindustry );
//	getPhonenumber().sendKeys(phnumber);
//	
//}
//public CreateaOrganizationsLogion(String orgname,String Weblink,String phnumber,String emaildel,String city,String state,String country ) {
//	getOriginectionname().sendKeys(orgname);
//	getWebsite().sendKeys(Weblink);
//	getPhonenumber().sendKeys(phnumber);
//	getEmail().sendKeys(emaildel);
//	getShipingcity().sendKeys(city);
//	getShipingstate().sendKeys(state);
//	getShipingcountry().sendKeys(country);
//	getsvaebutton().click();
//	
//	
//}
//
//
//}

package Objectrepo_pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * This class represents the Create Organization page (POM)
 * @author Gurubabu
 * @version 2025-11-10
 */
public class CreateOrganizationsPage {

    @FindBy(xpath = "//input[@name='accountname']")
    private WebElement organizationName;

    @FindBy(xpath = "//input[@name='website']")
    private WebElement website;

    @FindBy(xpath = "//input[@name='employees']")
    private WebElement employees;

    @FindBy(xpath = "//select[@name='industry']")
    private WebElement industryDropdown;

    @FindBy(xpath = "//input[@name='phone']")
    private WebElement phoneNumber;

    @FindBy(xpath = "//input[@name='email1']")
    private WebElement email;

    @FindBy(xpath = "//input[@name='ship_city']")
    private WebElement shippingCity;

    @FindBy(xpath = "//input[@name='ship_state']")
    private WebElement shippingState;

    @FindBy(xpath = "//input[@name='ship_country']")
    private WebElement shippingCountry;

    @FindBy(xpath = "//input[@title='Save [Alt+S]']")
    private WebElement saveButton;

    // Constructor
    public CreateOrganizationsPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    // Business methods (utilization)

    /** Create organization with basic details */
    public void createOrganization(String orgName, String orgWebsite, String numEmployees) {
        organizationName.sendKeys(orgName);
        website.sendKeys(orgWebsite);
        employees.sendKeys(numEmployees);
    }

    /** Create organization with industry and phone */
    public void createOrganization1(String orgName, String orgWebsite , String phone) {
        organizationName.sendKeys(orgName);
        website.sendKeys(orgWebsite);
        phoneNumber.sendKeys(phone);
    }

    /** Create organization with complete contact and address details */
    public void createOrganization(String orgName, String orgWebsite, String phone, String emailId,
                                   String city, String state, String country) {
        organizationName.sendKeys(orgName);
        website.sendKeys(orgWebsite);
        phoneNumber.sendKeys(phone);
        email.sendKeys(emailId);
        shippingCity.sendKeys(city);
        shippingState.sendKeys(state);
        shippingCountry.sendKeys(country);
    }
}

