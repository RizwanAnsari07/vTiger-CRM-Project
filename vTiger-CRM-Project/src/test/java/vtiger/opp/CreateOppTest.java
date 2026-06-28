package vtiger.opp;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Set;

import org.json.simple.parser.ParseException;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import ObjectRepository.HomePage;
import ObjectRepository.OppPage;
import baseutility.BaseClass;

/**
 * Test Case: Create Opportunities in CRM Application
 * 
 * Author : Rizwan
 * Experience : Automation Tester | 2 Years Tool Stack : Java + Selenium WebDriver
 * 
 * Objective: Automate the end-to-end flow of creating a new Opportunity
 * in the CRM application and validate successful creation.
 * 
 * Test Flow: 
 * 1. Launch Browser
 * 2. Login to CRM Application
 * 3. Navigate to Opportunities Module
 * 4. Create New Opportunity
 * 5. Validate Opportunity Creation
 * 6. Logout from Application
 * 7. Close Browser
 */
public class CreateOppTest extends BaseClass{
	@Test
	public void runOppTest() throws FileNotFoundException, IOException, ParseException {
		
		ExtentTest test=report.createTest("createOpp");

		HomePage hp = new HomePage(driver);
		hp.getOpplink().click();
		
		OppPage opp = new OppPage(driver);
		opp.getCreateOppIcon().click();
		
		String oppName="QA Engineer";
		opp.getOppNameField().sendKeys(oppName);
		
		String pid = driver.getWindowHandle();
		System.out.println("pid is Captured");
		
		opp.getSelectOrgDrop().click();
		
		Set<String> cids = driver.getWindowHandles();
		for (String id : cids) {
			String title = driver.switchTo().window(id).getTitle();
			System.out.println(title);
			if (!id.equals(pid)) {
				System.out.println("Comes to child Window");
				break;
			}
		}
		
		opp.getSelectOrg().click();
		driver.switchTo().window(pid);
		System.out.println("Returned to Parent Window");
		
		opp.getSaveBtn().click();
		String verifiedoppname=opp.getVerifyOppName().getText();
		if(oppName.equals(verifiedoppname)) {
			System.out.println("PASS : Opp is Varified");
			test.log(Status.PASS, "PASS : Opp is Varified");
		} else {
			System.out.println("FAIL : Opp Varification Failed");
			test.log(Status.FAIL, "FAIL : Opp Varification Failed");
		}
	}
}
