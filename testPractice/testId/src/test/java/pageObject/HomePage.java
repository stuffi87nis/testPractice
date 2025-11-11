package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;



public class HomePage  extends BasePage{
	
	
	@FindBy (how=How.XPATH, using="//input[@id='user-name']") WebElement usernameElement;
	@FindBy (how=How.XPATH, using="//input[@id='password']") WebElement passwordElement;
	@FindBy (how=How.XPATH, using="//input[@id='login-button']") WebElement loginBtnElement;
	
	public HomePage(WebDriver driver) {
		super(driver);
	}
	
	public void insertUsername(String usernameData) {
		usernameElement.sendKeys(usernameData);
	}
	
	public void insertPassword(String passwordData) {
		passwordElement.sendKeys(passwordData);
	}
	
	public void loginToThePage() {
		loginBtnElement.click();
	}
}
