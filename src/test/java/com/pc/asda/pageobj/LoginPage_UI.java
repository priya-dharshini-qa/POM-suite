package com.pc.asda.pageobj;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

/**
 * This class is to place locator/webelment details of login functionality
 * @param args
 */
public class LoginPage_UI extends BaseClass {
	static String username;
	static String password;
	static Properties props;
	static String expectedPgTitle;
	
	String usernameField = "//input[@aria-label='Email or phone number']";
	String usernameField_div = "";
	String usernameField_input = "";
	public static String getTitleFromPropFile() throws InterruptedException, IOException {
		// TODO Auto-generated method stub
		driver.get(props.getProperty(expectedPgTitle));
		return expectedPgTitle;
	}
	
	private WebElement getSignInBtnElment() {
		return driver.findElement(By.cssSelector("#root > div > header > div > div.top-nav > ul > li.sign-in_btn > a"));

	}

	private WebElement getUserNameField() {
		return driver.findElement(By.xpath(usernameField));
	}

	private WebElement getPasswordField() {
		// TODO Auto-generated method stub
		return driver.findElement(By.xpath("//input[@id='password']"));
	}

	public void clickSignInBtn() {
		WebElement signinbtn = getSignInBtnElment();
		signinbtn.click();

	}

	/** sample program to enter test in Username field with out any arguments 
	 * 
	 * @throws IOException
	 */
	public void enterTextInUsernameField() throws IOException {
		WebElement usernamefield = getUserNameField();
		readUsernameFromExcel();
		usernamefield.sendKeys(username);
		System.out.println(username);
		
	}

	public void enterTextInPasswordField() throws IOException {
		WebElement passwordfield = getPasswordField();
		readPasswordFromExcel();
		passwordfield.sendKeys(password);
		System.out.println(password);

	}

	private void readUsernameFromExcel() throws IOException {
		// TODO Auto-generated method stub
		File testdata1 = new File("./src/test/resources/testdata.xlsx");

		FileInputStream inputStream = new FileInputStream(testdata1);
		@SuppressWarnings("resource")
		XSSFWorkbook wb = new XSSFWorkbook(inputStream);
		XSSFSheet sheet = wb.getSheet("Login");
		XSSFRow row1 = sheet.getRow(1);
		XSSFCell cell = row1.getCell(0);

		String username = cell.getStringCellValue();
		// System.out.println("The value from excel: " + username);
	}

	private void readPasswordFromExcel() throws IOException {
		// TODO Auto-generated method stub
		File testdata2 = new File("./src/test/resources/testdata.xlsx");

		FileInputStream inputStream = new FileInputStream(testdata2);
		XSSFWorkbook wb = new XSSFWorkbook(inputStream);
		XSSFSheet sheet = wb.getSheet("Login");
		XSSFRow row2 = sheet.getRow(1);
		XSSFCell cell1 = row2.getCell(1);

		String password = cell1.getStringCellValue();
	}


}
