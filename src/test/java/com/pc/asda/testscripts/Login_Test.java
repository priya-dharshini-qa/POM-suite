package com.pc.asda.testscripts;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.pc.asda.commonelements.*;
import com.pc.asda.commonutils.CommonUtilities;
import com.pc.asda.commonutils.CommonUtilities.*;
import com.pc.asda.pageobj.*;

public class Login_Test extends BaseClass {
	static WebDriver driver;
	@Parameters("browser")
	@BeforeSuite
	public void initialiseBrowser() throws IOException {		
		Base_Methods.browserSetUp("browser");
		//browserSetUp("browser");
		}
	@BeforeTest
	public void loadWebPage() throws InterruptedException, IOException {
		Base_Methods baseMethod = new Base_Methods();
		baseMethod.loadURL();
		baseMethod.acceptCookies();
		
		String actualTitle= CommonUtilities.getPageTitle();		
		String expectedTitle=LoginPage_UI.getTitleFromPropFile();		
		SoftAssert softAssert=new SoftAssert();		
		softAssert.assertEquals(expectedTitle,actualTitle,"Title dont match");		
	}
	@AfterSuite
	public void tearDown() {
		driver.quit();
	}
	@Test
	public void loginTest() throws InterruptedException, IOException {
		
		
		LoginPage_UI login = new LoginPage_UI();
		login.clickSignInBtn();
		Thread.sleep(1000);
		login.enterTextInUsernameField();
		Thread.sleep(1000);
		Reporter.log("entered username");
		System.out.println("entered username");
		login.enterTextInPasswordField();
		Thread.sleep(1000);
		Reporter.log("entered password");
		System.out.println("entered password");
		// ScreenCaptureWithCustomDateTime();
		Thread.sleep(1000);
	}

	
}
