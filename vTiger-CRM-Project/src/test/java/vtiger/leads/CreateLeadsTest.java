package vtiger.leads;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.json.simple.parser.ParseException;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import ObjectRepository.HomePage;
import ObjectRepository.LeadsPage;
import baseutility.BaseClass;

/**
 * Test Case: Create Leads in CRM Application
 * 
 * Author : Rizwan
 * Experience : Automation Tester | 2 Years Tool Stack : Java + Selenium WebDriver
 * 
 * Objective: Automate the end-to-end flow of creating a new Lead
 * in the CRM application and validate successful creation.
 * 
 * Test Flow: 
 * 1. Launch Browser
 * 2. Login to CRM Application
 * 3. Navigate to Leads Module
 * 4. Create New Lead
 * 5. Validate Lead Creation
 * 6. Logout from Application
 * 7. Close Browser
 */
public class CreateLeadsTest extends BaseClass {
	@Test
	public void runLeadTest() throws FileNotFoundException, IOException, ParseException, InterruptedException {

		ExtentTest test = report.createTest("createLead");
		
		HomePage hp = new HomePage(driver);
		hp.getLeadslink().click();

		LeadsPage lp = new LeadsPage(driver);
		lp.getCreateLeadIcon().click();

		String firstName = "Mohd";
		String lastName = "Rizwan";
		String companyName = "google";

		lp.getFirstNameField().sendKeys(firstName);
		lp.getLastNameField().sendKeys(lastName);
		lp.getCompanyNameField().sendKeys(companyName);
		lp.getSaveBtn().click();

		String verifyLastName = lp.getVerifyLastName().getText();
		String verifyCompanyName = lp.getVerifyCompany().getText();

		if (lastName.equals(verifyLastName) && companyName.equals(verifyCompanyName)) {
			test.log(Status.PASS, "PASS : Lead is Varified");
			System.out.println("PASS : Lead is Varified");
		} else {
			test.log(Status.FAIL, "FAIL : Lead Verification Failed");
			System.out.println("FAIL : Lead Verification Failed");
		}	
	}
}