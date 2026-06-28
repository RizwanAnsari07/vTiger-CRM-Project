package vtiger.products;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.json.simple.parser.ParseException;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import ObjectRepository.HomePage;
import ObjectRepository.ProductPage;
import baseutility.BaseClass;
import generic_utility.WebdriverUtility;

/**
 * Test Case: Create Products in CRM Application
 * 
 * Author : Rizwan
 * Experience : Automation Tester | 2 Years Tool Stack : Java + Selenium WebDriver
 * 
 * Objective: Automate the end-to-end flow of creating a new Product
 * in the CRM application and validate successful creation.
 * 
 * Test Flow: 
 * 1. Launch Browser
 * 2. Login to CRM Application
 * 3. Navigate to Products Module
 * 4. Create New Product
 * 5. Validate Product Creation
 * 6. Logout from Application
 * 7. Close Browser
 */
public class CreateProductTest extends BaseClass {
	@Test
	public void runProductTest() throws FileNotFoundException, IOException, ParseException, InterruptedException {
		
		ExtentTest test=report.createTest("createProduct");

		WebdriverUtility wdUtil = new WebdriverUtility(driver);
		
		HomePage hp = new HomePage(driver);
		wdUtil.waitAndClick(hp.getProductlink());
		
		ProductPage pp = new ProductPage(driver);
		pp.getCreateProduct().click();
		
		String productName = "Lenovo";
		pp.getProductNameField().sendKeys(productName);
		pp.getSavebtn().click();
		
		String verifyProductName = pp.getVerifyProductName().getText();

		if (productName.equals(verifyProductName)) {
			test.log(Status.PASS, "PASS : Product Created Successfully");
			System.out.println("PASS : Product Created Successfully");
		} else {
			test.log(Status.FAIL, "FAIL : Product Verification Failed");
			System.out.println("FAIL : Product Verification Failed");
	    }
	}
}