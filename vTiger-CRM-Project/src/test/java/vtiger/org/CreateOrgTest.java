package vtiger.org;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import ObjectRepository.HomePage;
import ObjectRepository.OrgPage;
import baseutility.BaseClass;
import generic_utility.JavaUtility;

/**
 * Test Case: Create Organization in CRM Application
 * 
 * Author : Rizwan 
 * Experience : Automation Tester | 2 Years Tool Stack : Java + Selenium WebDriver
 * 
 * Objective: Automate the end-to-end flow of creating a new Organization
 * in the CRM application and validate successful creation.
 * 
 * Test Flow: 
 * 1. Launch Browser
 * 2. Login to CRM Application
 * 3. Navigate to Organizations Module
 * 4. Create New Organization
 * 5. Validate Organization Creation
 * 6. Logout from Application
 * 7. Close Browser
 */

public class CreateOrgTest extends BaseClass {
	@Test
	public void runOrgTest() throws InterruptedException {
		
		ExtentTest test = report.createTest("createOrg");

		HomePage hp = new HomePage(driver);
		hp.getOrglink().click();

		OrgPage op = new OrgPage(driver);
		op.getOrgCreateIcon().click();

		int randomNum = JavaUtility.getRandomNum();
		String orgName = "AutomationWithRizwan_" + randomNum;
		op.getOrgNameField().sendKeys(orgName);
		op.getSaveBtn().click();
		
		String actualOrgName = op.getVerifyOrgNameField().getText();
		
		if (actualOrgName.equals(orgName)) {
			test.log(Status.PASS, "PASS : Organization Created Successfully");
			System.out.println("PASS : Organization Created Successfully");
		} else {
			test.log(Status.FAIL, "PASS : Organization Creation Failed");
			System.out.println("PASS : Organization Creation Failed");
		}
	}
}
