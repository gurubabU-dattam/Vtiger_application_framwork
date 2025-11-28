package Testripo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Objectrepo_pom.CreateLeadInformation;
import Objectrepo_pom.Homepage;
import Objectrepo_pom.LeadsPage;
import utility.BaseClass;

@Listeners(utility.Listenersimplamentation.class)
public class TC_002Test extends BaseClass {
@Test(groups= {"sanity"})
public void test() throws EncryptedDocumentException, IOException {
	Homepage h= new Homepage(driver);
	h.clickonLeadsmenu();
	 LeadsPage l=new  LeadsPage(driver);
	 l.clickoncreateleadicon();
	String Lname=Uexcel.getSingleDataFromexcel("Leads", 4, 1);
	String compony=Uexcel.getSingleDataFromexcel("Leads", 4, 2);
	String titel=Uexcel.getSingleDataFromexcel("Leads", 4, 3);
	String mobile=Uexcel.getSingleDataFromexcel("Leads", 4, 5);
	CreateLeadInformation c= new CreateLeadInformation(driver);
	c.createLeadWithContact(Lname,compony, titel,mobile);
}

}
