package Testripo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Objectrepo_pom.CreateOrganizationsPage;
import Objectrepo_pom.Homepage;
import Objectrepo_pom.OriginationPage;
import utility.BaseClass;

@Listeners(utility.Listenersimplamentation.class)
public class TC_006Test extends BaseClass {
	@Test(groups= {"sanity"})
	public void test() throws EncryptedDocumentException, IOException {
		Homepage h= new Homepage(driver);
		h.clickonoragnactionment();
		OriginationPage o=new OriginationPage(driver);
		o.ClickOriginationPage();
		String orname=Uexcel.getSingleDataFromexcel("Organization", 7, 1);
		String website=Uexcel.getSingleDataFromexcel("Organization", 7, 2);
		String phonenum=Uexcel.getSingleDataFromexcel("Organization", 7, 3);
		String Email=Uexcel.getSingleDataFromexcel("Organization", 7, 4);
		String city=Uexcel.getSingleDataFromexcel("Organization", 7, 5);
		String state=Uexcel.getSingleDataFromexcel("Organization", 7, 6);
		String country=Uexcel.getSingleDataFromexcel("Organization", 7, 7);
		CreateOrganizationsPage or =new CreateOrganizationsPage(driver);
		or.createOrganization(orname, website, phonenum, Email, city, state, country);
		
	}

}
