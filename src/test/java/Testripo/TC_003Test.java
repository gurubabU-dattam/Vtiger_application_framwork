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
public class TC_003Test extends BaseClass {
	@Test(groups= {"smoke"})
public void test() throws EncryptedDocumentException, IOException {
 Homepage h= new Homepage(driver);
 h.clickonLeadsmenu();
 LeadsPage l=new  LeadsPage(driver);
 l.clickoncreateleadicon();
 String Lname=Uexcel.getSingleDataFromexcel("LEADS", 8, 1);
 String componey =Uexcel.getSingleDataFromexcel("LEADS", 8, 2);
 String titel=Uexcel.getSingleDataFromexcel("LEADS", 8, 3);
 String Mobile=Uexcel.getSingleDataFromexcel("LEADS", 8, 5);
 String city=Uexcel.getSingleDataFromexcel("LEADS", 8, 6);
 String country=Uexcel.getSingleDataFromexcel("LEADS", 8, 7);
 String state=Uexcel.getSingleDataFromexcel("LEADS", 8, 8);
 CreateLeadInformation c= new CreateLeadInformation(driver);
c.createLeadFullDetails(Lname, componey, titel, Mobile, city, state, country);
 
}
}
