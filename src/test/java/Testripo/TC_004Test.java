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
public class TC_004Test extends BaseClass {
	@Test(groups= {"smoke"})
public void test() throws EncryptedDocumentException, IOException {
		Homepage h= new Homepage(driver);
		h.clickonoragnactionment();
		OriginationPage o=new OriginationPage(driver);
		o.ClickOriginationPage();
		String orname=Uexcel.getSingleDataFromexcel("Organization", 1, 1);
		String website=Uexcel.getSingleDataFromexcel("Organization", 1, 2);
		String employs=Uexcel.getSingleDataFromexcel("Organization", 1, 3);
		CreateOrganizationsPage cr = new CreateOrganizationsPage(driver);
		cr.createOrganization(orname, website, employs);
}
}
