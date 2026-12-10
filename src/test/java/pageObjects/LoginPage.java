package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{
	WebDriver driver;
public LoginPage (WebDriver driver)
{
	super(driver);
}
//locators
@FindBy(xpath="(//input[@id='login-email'])[1]")
WebElement eaddress;
@FindBy(xpath="(//input[@id='login-password'])[1]")
WebElement pwd;
@FindBy(xpath="(//button[normalize-space()='Sign In'])[1]")
WebElement signinbtn;
//action methods
public void emailaddress(String eadd)
{
	eaddress.sendKeys(eadd);
}
public void password(String pw)
{
	pwd.sendKeys(pw);
}
public void signin()
{
	signinbtn.click();
}
}
