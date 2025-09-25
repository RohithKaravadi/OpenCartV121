package testCases;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;

public class TC_001AccountRegistrationTest {

	
 public WebDriver driver;
	
 @BeforeClass
 public void steup()
	{
		driver= new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/register");
		driver.manage().window().maximize();
	   
	}
 
 
 @AfterClass
public void tearDown()
{
	driver.quit();
}
 @Test
public void verify_account_registration()
{
	
	HomePage hp = new HomePage(driver);
	hp.ClickMyAccount();
	hp.ClickRegister();
	
	
	AccountRegistrationPage repage= new AccountRegistrationPage(driver);
	repage.setFirstName(randomString());
	repage.setLasttName(randomString());
	repage.setEmail(randomString()+"@gmail.com");// randomly generated the email
	repage.setTelephone("7235612347");
	
	repage.setPassword("xvz123456789");
	repage.setConfirmPassword("xvz123456789");
	repage.setPrivacyPolicy();
	repage.SetButton();
	

String Confmsg = repage.getConfirmationMsg();
Assert.assertEquals(Confmsg, "Your Account Has Been Created");

}
 
 public String randomString() {
	 
	 String generatedString = RandomStringUtils.randomAlphabetic(5);
	 return generatedString;
 }
}
