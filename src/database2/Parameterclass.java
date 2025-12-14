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
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Parameterclass {
	Random rand = new Random();
	WebDriver driver=new ChromeDriver();;
	Date timestamp = new Date();
	ResultSet rs;
	Connection con;
	Statement stmt;
	String firstname;
	String Lastname;
	String address1;
	String email;
	String postalcode;
	String city;
	String Password="abc123###";
	String LoginName;
	String [] customersnum = {"112","114","119","121"};
	int randomnum = rand.nextInt(customersnum.length);
	String cusomernumber =customersnum[randomnum];
	String QueryToRead ="select * from customers where customerNumber="+cusomernumber;
	Boolean exceptedValue= true;
	int randomnum1=rand.nextInt(45678);
	int randomnum2=rand.nextInt(9876);
	String randomnum3 =Integer.toString(randomnum1*randomnum2);
	public void TheSetUp() throws SQLException {
		driver.get("https://automationteststore.com/index.php?rt=account/create");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.manage().window().maximize();
		con = DriverManager.getConnection( "jdbc:mysql://localhost:3306/classicmodels","root","abc123");
	}
	
public void scrollAndScreenshot(int TheValueWherescrollto,String screenshotorder) throws IOException {
	
	JavascriptExecutor js =(JavascriptExecutor)driver;
	js.executeScript("window.scrollTo(0,arguments[0])",TheValueWherescrollto);
	
	
	TakesScreenshot ts=(TakesScreenshot)driver;
	File screenshotsfile = ts.getScreenshotAs(OutputType.FILE);
 	String filename =timestamp.toString().replace(":", "-")+screenshotorder;
	 FileUtils.copyFile(screenshotsfile, new File("src/screenshot/" +filename+".jpg"));
	
}

}
