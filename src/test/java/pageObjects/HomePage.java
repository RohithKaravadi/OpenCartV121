package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage

{     WebDriver driver;

	public HomePage(WebDriver driver) {
		super(driver);
			
	}
	
	
	@FindBy(xpath="//span[normalize-space='MyAccount']")
	WebElement InkMyAccount;
	
	@FindBy(xpath="//span[normalize-space='Register']")
	WebElement InkRegister;
	@FindBy(linkText = "Login")	// Login Link added in steps
WebElement linkLogin;
	
	public void ClickMyAccount()
	{
		InkMyAccount.click();
	}
   public void ClickRegister() 
   {
       InkRegister.click();
   }
	
	
   public void ClickLogin() 
   {
       linkLogin.click();
   }
}
