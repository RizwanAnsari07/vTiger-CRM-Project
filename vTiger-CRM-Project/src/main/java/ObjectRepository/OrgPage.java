package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrgPage {

	public OrgPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css="img[title='Create Organization...']")
	private WebElement plusicon;
	
	public WebElement getOrgCreateIcon() {
		return plusicon;
	}

	public WebElement getOrgNameField() {
		return orgNameField;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}

	public WebElement getVerifyOrgNameField() {
		return verifyOrgNameField;
	}

	@FindBy(name="accountname")
	private WebElement orgNameField;
	
	@FindBy(css="input[title='Save [Alt+S]']")
	private WebElement saveBtn;
	
	@FindBy(id="dtlview_Organization Name")
	private WebElement verifyOrgNameField;
}