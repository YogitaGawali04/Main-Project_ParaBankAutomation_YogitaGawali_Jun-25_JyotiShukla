package utilities;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseClass {
	
	 public static WebDriver driver;

	    @BeforeMethod
	    public void launchBrowser() {
			String browserName=readDataFromPropertiesFile("browser");
			if(browserName.equalsIgnoreCase("chrome")) {
				 driver=new ChromeDriver();
			}
			else if(browserName.equalsIgnoreCase("edge")) {
				 driver=new EdgeDriver();
			}
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get(readDataFromPropertiesFile("url"));
		}

	    @AfterMethod
	    public void tearDown() {
	        if(driver != null) {
	            driver.quit();
	        }
	    }
	    
	    public String getUserName() {
	    	return readDataFromPropertiesFile("username");
	        
	    }
	    
	    public String getPassword() {
	    	return readDataFromPropertiesFile("password");        
	    }
		
		public String readDataFromPropertiesFile(String key) {
			
			FileReader fr=null;
			try {
				fr=new FileReader("./config.properties");
			}catch(FileNotFoundException e) {
				e.printStackTrace();
			}
			
			Properties prop=new Properties();
			try {
				prop.load(fr);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return prop.getProperty(key);
			
		}
		
		
		
		public String getPageTitle() {
			return driver.getTitle();
		}
		
		public void sendKeys(WebElement element, String text) {
			element.sendKeys(text);
		}
		
		public void clickOnElement(WebElement element) {
			element.click();
		}
		
		public String getCurrentUrl() {
			return driver.getCurrentUrl();
		}
		
		public void scrollToAnElement(WebElement element) {
			JavascriptExecutor js=(JavascriptExecutor) driver;
			js.executeScript("arguments[0].scrollIntoView();", element);
		}
		
		public void waitUntilTheElementIsVisible(WebElement element, int time) {
			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(time));
			wait.until(ExpectedConditions.visibilityOf(element));
		}


}
