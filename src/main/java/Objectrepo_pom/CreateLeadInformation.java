package Objectrepo_pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utility.Seleneamutility;

/**
 * This is the business class for creating a new Lead in the application.
 * @author Gurubabu
 * @version 2025-11-05
 */
public class CreateLeadInformation {

    @FindBy(xpath = "//input[@name=\"firstname\"]")
    private WebElement firstName;

    @FindBy(xpath = "//input[@name=\"lastname\"]")
    private WebElement lastName;

    @FindBy(xpath = "//input[@name=\"company\"]")
    private WebElement companyName;

    @FindBy(xpath = "//input[@name='designation']")
    private WebElement title;

    @FindBy(xpath = "//select[@name=\"leadsource\"]")
    private WebElement leadSource;

    @FindBy(xpath = "//input[@name='mobile']")
    private WebElement mobileNumber;

    @FindBy(xpath = "//input[@name='noofemployees']")
    private WebElement numberOfEmployees;

    @FindBy(xpath = "//input[@name='city']")
    private WebElement city;

    @FindBy(xpath = "//input[@name='state']")
    private WebElement state;

    @FindBy(xpath = "//input[@name='country']")
    private WebElement country;

    @FindBy(xpath = "//input[@name='website']")
    private WebElement website;

    @FindBy(xpath = "//input[@name='email1']")
    private WebElement email;

    @FindBy(xpath = "//input[@fdprocessedid='ikf96m']")
    private WebElement saveButton;

    private Seleneamutility util;

    // Constructor
    public CreateLeadInformation(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    // Getters
    public WebElement getFirstName() { return firstName; }
    public WebElement getLastName() { return lastName; }
    public WebElement getCompanyName() { return companyName; }
    public WebElement getTitle() { return title; }
    public WebElement getLeadSource() { return leadSource; }
    public WebElement getMobileNumber() { return mobileNumber; }
    public WebElement getNumberOfEmployees() { return numberOfEmployees; }
    public WebElement getCity() { return city; }
    public WebElement getState() { return state; }
    public WebElement getCountry() { return country; }
    public WebElement getWebsite() { return website; }
    public WebElement getEmail() { return email; }
    public WebElement getSaveButton() { return saveButton; }

    // Business logic methods
    public void createLeadBasicInfo(String first, String last, String company) {
        firstName.sendKeys(first);
        lastName.sendKeys(last);
        companyName.sendKeys(company);
    }

    public void createLeadWithContact(String last, String company, String titleValue, String mobile) {
        lastName.sendKeys(last);
        companyName.sendKeys(company);
        title.sendKeys(titleValue);
        mobileNumber.sendKeys(mobile);
    }

    public void createLeadFullDetails(String lname,String company,String titel,  String mobile,  
                                      String cityName, String stateName, String countryName) {
    	lastName.sendKeys(lname);
        companyName.sendKeys(company);
        title.sendKeys(titel);
        mobileNumber.sendKeys(mobile);
        city.sendKeys(cityName);
        state.sendKeys(stateName);
        country.sendKeys(countryName);
    }
}

