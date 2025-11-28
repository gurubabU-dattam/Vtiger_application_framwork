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
public class TC_005Test extends BaseClass {
	@Test(groups= {"sanity"})
	public void test() throws EncryptedDocumentException, IOException {
		Homepage h= new Homepage(driver);
		h.clickonoragnactionment();
		OriginationPage o=new OriginationPage(driver);
		o.ClickOriginationPage();
		String orname=Uexcel.getSingleDataFromexcel("Organization", 4, 1);
		String website=Uexcel.getSingleDataFromexcel("Organization", 4, 2);
		String phonenumber=Uexcel.getSingleDataFromexcel("Organization", 4, 4);
		CreateOrganizationsPage cro = new CreateOrganizationsPage(driver);
		cro.createOrganization1(orname, website, phonenumber);
	}

}
