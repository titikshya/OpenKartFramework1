package testCases;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.text.RandomStringGenerator;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {
	
	public static WebDriver driver;
	public Logger logger;
	public Properties p;
	@BeforeClass(groups={"sanity","regression"})
	@Parameters({"os","browser"})
	public void setup(String os,String br) throws IOException
	{
		
		//config.properties
		FileReader file=new FileReader("./src//test//resources//config.properties");
		p=new Properties();
		p.load(file);
		
	
		logger=LogManager.getLogger(this.getClass());
		
		switch(br.toLowerCase())
		{
		case "chrome":		driver=new ChromeDriver();
		break;
		
		case "edge":        driver=new EdgeDriver();
		break;
		
		case "firefox":     driver=new FirefoxDriver();
		break;
		
		default:System.out.println("Invalid browser name");
		return;
		

		}
		
		
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		
		driver.get(p.getProperty("appUrl"));
		driver.manage().window().maximize();
	}
	
	@AfterClass(groups={"sanity","regression"})
	public void tearDown()
	{
		driver.quit();
	}
	
	public String randomeNumber()
	{
	RandomStringGenerator generator = new RandomStringGenerator.Builder().withinRange('0', '9').build();
	String generatednumber = generator.generate(10);
	return generatednumber;
	}
	
	public String randomeString()
	{
	RandomStringGenerator generator = new RandomStringGenerator.Builder().withinRange('a', 'z').build();
	String generatedString = generator.generate(10);
	return generatedString;
	}

	public String randomeAlphaNumeric()
	{
	RandomStringGenerator generator1 = new RandomStringGenerator.Builder().withinRange('0', '9').build();
	String generatednumber = generator1.generate(10);
	
	RandomStringGenerator generator2 = new RandomStringGenerator.Builder().withinRange('a', 'z').build();
	String generatedString = generator2.generate(10);
	
	
	return (generatednumber+"@"+generatedString);
	}
	
	
	public String captureScreen(String tname) throws IOException {

		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
				
		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\" + tname + "_" + timeStamp + ".png";
		File targetFile=new File(targetFilePath);
		
		sourceFile.renameTo(targetFile);
			
		return targetFilePath;

	}



	

}
