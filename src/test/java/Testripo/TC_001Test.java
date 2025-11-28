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
public class TC_001Test extends BaseClass {
	@Test(retryAnalyzer =utility.RetryAnalyzerimplementation.class,groups= {"smoke"})
	public void test() throws EncryptedDocumentException, IOException {
		Homepage h= new Homepage(driver);
		h.clickonLeadsmenu();
		LeadsPage l= new LeadsPage(driver);
		l.clickoncreateleadicon();
		String fname=Uexcel.getSingleDataFromexcel("Leads", 1, 1);
		String lname=Uexcel.getSingleDataFromexcel("Leads", 1, 2);
		String oname=Uexcel.getSingleDataFromexcel("Leads", 1, 3);
		CreateLeadInformation c=new CreateLeadInformation(driver);
		c.createLeadBasicInfo(fname,lname, oname);
		
		
	}
	
}
