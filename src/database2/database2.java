package database2;

import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.Duration;
import java.util.Date;
import java.util.Random;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.openqa.selenium.TakesScreenshot;

public class database2 extends Parameterclass{

	
	
	@BeforeTest
	public void startUp() throws SQLException {
		
		TheSetUp() ;
	}
	@BeforeMethod
	public void thisissomthingthatRunBeforeEachTest() throws SQLException {
		stmt =con.createStatement(); 
		
	}
	

	@Test(priority=1)
	public void ReadTheDatafromDataBase() throws SQLException, IOException, InterruptedException {
	
		rs=stmt.executeQuery(QueryToRead);
        while(rs.next()) {

        	firstname =rs.getString("contactFirstName").replace(" ", "_");
        	Lastname  = rs.getString("contactLastName").replace(" ", "_");
        	address1=rs.getString("addressLine1");
           email =firstname + Lastname +rand.nextInt(5665)+"@gmail.com"; // do not have the email field in database
           postalcode=rs.getString("postalCode");
           city=rs.getString("city");
           
        }
	}
	
	
	@Test(priority=2)
	
	    public void fillthedatainTheElement() throws InterruptedException, IOException {
     	WebElement FirstNameInputField =driver.findElement(By.id("AccountFrm_firstname"));
    	WebElement lastNameInputField =driver.findElement(By.id("AccountFrm_lastname"));
    	WebElement emailInputField =driver.findElement(By.id("AccountFrm_email"));
    	WebElement AddressInputField =driver.findElement(By.id("AccountFrm_address_1"));
    	WebElement counryselect = driver.findElement(By.id("AccountFrm_country_id"));
    	WebElement stateselect = driver.findElement(By.id("AccountFrm_zone_id"));
    	WebElement postalcodeinputfield =driver.findElement(By.id("AccountFrm_postcode"));
    	WebElement cityinputfield =driver.findElement(By.id("AccountFrm_city"));
    	WebElement loginnameinputfield =driver.findElement(By.id("AccountFrm_loginname"));
    	WebElement passwordinputfield =driver.findElement(By.id("AccountFrm_password"));
    	WebElement passwordconfinputfield =driver.findElement(By.id("AccountFrm_confirm"));
    	WebElement policyCheckBox = driver.findElement(By.id("AccountFrm_agree"));
    	WebElement ContinueButton = driver.findElement(By.xpath("//button[@title='Continue']"));
    	
    	
    	FirstNameInputField.sendKeys(firstname);
    	lastNameInputField.sendKeys(Lastname);
   
    	emailInputField.sendKeys(email);
    	
    	AddressInputField.sendKeys(address1);
    	scrollAndScreenshot(200,"1");
        //country select
    	Select MyCounrySelector = new Select(counryselect);
    	MyCounrySelector.selectByIndex(3);
    	Thread.sleep(3000);
    	//state select
    	Select MystateSelector = new Select(stateselect);
    	MystateSelector.selectByIndex(5);
    	
    	postalcodeinputfield.sendKeys(postalcode);
    	cityinputfield.sendKeys(city);
    	LoginName =firstname+Lastname+randomnum3;
    	scrollAndScreenshot(600,"2");
    	loginnameinputfield.sendKeys(LoginName);
    	passwordinputfield.sendKeys(Password);
    	passwordconfinputfield.sendKeys(Password);
   
    	policyCheckBox.click();
    	scrollAndScreenshot(1000,"3");
    	ContinueButton.click();
    	Thread.sleep(1000);
    	Boolean ActculValue = driver.getPageSource().contains("Welcome back");
    	Assert.assertEquals(ActculValue, exceptedValue);
    	
	}


	@AfterTest
	public void Afterlogin() {}

}
