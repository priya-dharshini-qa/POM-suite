package com.pc.asda.commonutils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CommonUtilities {
	public static String url ;
	static WebDriver driver;
	
	static String xpath = "/html/body/div[2]/div[3]/div/div[1]/div/div[2]/div/button[1]";

	/**
	 * This method loads the property file
	 * @throws IOException 
	 */
	public static void propertyFileSetUp() throws IOException {
		// TODO Auto-generated method stub
		FileReader reader = new FileReader("./src/test/resources/propertyfile/Config.property");
		Properties props=new Properties(); 
		props.load(reader); 
		System.out.println("in propertyFileSetUp() method");
	
	}	

	/**
	 * This method maximises the window
	 */
	public static void maxmizeWindow() {
		driver.manage().window().maximize();
	}
	/**
	 * This method minimises the window
	 */
	public static void minimizeWindow() {
		driver.manage().window().minimize();
	}

	/**
	 * PageLoad using implicit wait
	 */
	public static void pageLoadTimeout() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	
	/**
	 * This method is to delete all cookies
	 */
	public static void deleteCookies() {
		driver.manage().deleteAllCookies();

	}

	/**
	 * This method returns page title as String
	 * 
	 * @return
	 */
	public static String getPageTitle() {

		return driver.getTitle();
	}
	/** This method loads the excel test data
	 * @throws FileNotFoundException 
	 * 
	 */
	public void loadExcel() throws FileNotFoundException {
		File testdata1 = new File("./src/test/resources/testdata.xlsx");
		FileInputStream inputStream = new FileInputStream(testdata1);
	}
/**
 * This method captures screenshot with DateTimestamp
 */
	protected static void ScreenCaptureWithCustomDateTime() {
		// TODO Auto-generated method stub
		String currentDir = System.getProperty("user.dir");
		String path = "src/test/resources/screenshot/";
		String extension = ".jpeg";
		String dateTime = getDateTime();

		try {
			File srcfile1 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			System.out.println(currentDir + path + dateTime + extension);
			FileUtils.copyFile(srcfile1, new File(currentDir + path + dateTime + extension));
			System.out.println("screenshot captured");
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("Failed to capture screenshot");
		}
	}

	private static String getDateTime() {
		// TODO Auto-generated method stub
		DateFormat dateFormat = new SimpleDateFormat("dd_MMM_YYYY_h_M_s_sss");
		Date date = new Date();
		String dateAndTimeOfError = dateFormat.format(date);
		System.out.println("date and time captured " + dateAndTimeOfError);
		return dateAndTimeOfError;
	}


	
}
