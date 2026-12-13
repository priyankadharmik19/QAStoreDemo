package testCases;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObjects.LoginPage;
import testBase.BaseClass;

public class TC_LoginPage extends BaseClass{
WebDriver driver;
@BeforeClass
public void setup()
{
	driver=new ChromeDriver();
	driver.manage().deleteAllCookies();
	driver.get("https://qa.randomly.online/login");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.manage().window().maximize();
}
@AfterClass
public void tearDown()
{
	driver.quit();
}
@Test
public void login()
{
	try {
	//logger.info("************Starting TC_LoginPage************");
	LoginPage lp=new LoginPage(driver);
	lp.emailaddress(p.getProperty("emailaddress"));
	lp.password(p.getProperty("password"));
	lp.signin();
	//logger.info("************clicked on signin************");
	}
	catch(Exception e)
	{
		//logger.error("Test failed....");
		//logger.debug("Debug logs....");
		//Assert.fail;
	}
	}
}

