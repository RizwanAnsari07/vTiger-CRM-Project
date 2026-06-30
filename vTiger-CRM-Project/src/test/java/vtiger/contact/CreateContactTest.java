package vtiger.contact;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.json.simple.parser.ParseException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import ObjectRepository.ContactPage;
import ObjectRepository.HomePage;
import baseutility.BaseClass;
import generic_utility.WebdriverUtility;

/**
 * Test Case: Create Contacts in CRM Application
 * 
 * Author : Rizwan
 * Experience : Automation Tester | 2 Years Tool Stack : Java + Selenium WebDriver
 * 
 * Objective: Automate the end-to-end flow of creating a new Contact
 * in the CRM application and validate successful creation.
 * 
 * Test Flow: 
 * 1. Launch Browser
 * 2. Login to CRM Application
 * 3. Navigate to Contacts Module
 * 4. Create New Contact
 * 5. Validate Contact Creation
 * 6. Logout from Application
 * 7. Close Browser
 */
public class CreateContactTest extends BaseClass {
	@Test
	public void runContactTest(String browser) throws FileNotFoundException, IOException, ParseException {

		ExtentTest test = report.createTest("createContact");

		WebdriverUtility Wutil = new WebdriverUtility(driver);
		
		HomePage hp = new HomePage(driver);
		hp.getContactlink().click();
		
		ContactPage cp = new ContactPage(driver);
		cp.getCreateContactIcon().click();
		
		WebElement dropdown1 = cp.getFirstNameDrop();
		Wutil.selectDropdownByIndex(dropdown1, 1);
		
		String firstName = "Rizwan";
		cp.getFirstNameField().sendKeys(firstName);
		String lastName = "Ansari";
		cp.getLastNameField().sendKeys(lastName);
		cp.getSaveContact().click();

		String verifiedFirstname = cp.getVerifyFirstName().getText();
		String verifiedLastname = cp.getVerifyLastName().getText();
		Assert.assertEquals(firstName, verifiedFirstname);
		Assert.assertEquals(lastName, verifiedLastname);
		
		if (firstName.equals(verifiedFirstname) && lastName.equals(verifiedLastname)) {
			test.log(Status.PASS, "PASS : Contact is Varified");
			System.out.println("PASS : Contact is Varified");
		} else {
			test.log(Status.FAIL, "FAIL : Contact Verification Failed");
			System.out.println("FAIL : Contact Verification Failed");
		}
	}
}