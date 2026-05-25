package com.pc.asda.commonelements;
import com.pc.asda.commonutils.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

/**
 * This class contains common functionalities in the framework
 * 
 * @param args
 */
public class Base_Methods {

	static WebDriver driver;
	public  String url;
	static Properties props;
	public static String cookies;
	
	//static String xpath = "/html/body/div[2]/div[3]/div/div[1]/div/div[2]/div/button[1]";
	/**
	 * browser selection method
	 * @param browser
	 */
	
	public static void browserSetUp(String browser) {
		
		switch (browser) {
		case "chrome":
			driver = new ChromeDriver();
			break;

		case "firefox":
			driver = new FirefoxDriver();
			break;

		case "edge":
			driver = new FirefoxDriver();
			break;

		}}

	
/**
 * This method is to load URL
 * @param url
 * @return 
 * @throws InterruptedException
 * @throws IOException 
 */
	public  void loadURL() throws InterruptedException, IOException {
		// TODO Auto-generated method stub
		System.out.println("in loadURL method");
		CommonUtilities.propertyFileSetUp();
		System.out.println("loaded prop file");
		System.out.println(props.getProperty(url));
		String pgUrl=props.getProperty(url);
		driver.get(pgUrl);
		
		//driver.get(CommonUtilities.readUrlFromPropFile());
	}
	/** This method returns the cookies locator value
	 * 
	 * @return cookies xpath
	 */
	public static WebElement getAcceptCookies() {
		return driver.findElement(By.xpath(props.getProperty(cookies)));
	}
/**
 * This method is to accept the cookies
 */
	public void acceptCookies() {		
		WebElement acceptCookies = getAcceptCookies();
		acceptCookies.click();
	}	
		
		
		
		

	

	



}
