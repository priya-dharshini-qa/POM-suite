package com.pc.asda.pageobj;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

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
 * This class contains common functionalities
 * 
 * @param args
 */
public class BaseClass {

	static WebDriver driver;
	public static String url = null;
	

	@Parameters("browser")
	@BeforeSuite
	public void browserSetUp(String browser) {
		//add other browsers too//switch case
		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else {
			driver = new FirefoxDriver();
		}
	}

	@BeforeTest
	private void urlSetUp(String url) throws InterruptedException {
		// TODO Auto-generated method stub
	//	ReadUrlFromTextFile();
		Thread.sleep(3000);
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		String xpath = "/html/body/div[2]/div[3]/div/div[1]/div/div[2]/div/button[1]";
		// accept cookies
		WebElement acceptcookies = driver.findElement(By.xpath(xpath));
		acceptcookies.click();
		System.out.println("accepted the cookies");
		String actualTitle = driver.getTitle();
		String expectedTitle = "Asda.com - Online Food Shopping, George, & more";
		if (actualTitle.contentEquals(expectedTitle)) {
			System.out.println("Launched website: " + expectedTitle);
		} else {
			System.out.println("Error in launching URL");
		}
	}

	
	
	
	
	}
