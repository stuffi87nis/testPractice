package testBase;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pageObject.HomePage;

public class SetUpClass {

	protected WebDriver driver;
	public Properties properties;	
	
	
	@BeforeTest
	public void loader() throws IOException {
		FileReader file = new FileReader("./src/test//resources//config.properties");
		properties= new Properties();
		properties.load(file);
	}
	
	
	@BeforeClass
	public void setUp() throws IOException {
		ChromeOptions options = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<>();
		prefs.put("profile.password_manager_leak_detection", false);
		prefs.put("profile.credential_enable_service", false);
		
		options.setExperimentalOption("prefs", prefs);
		
		SetUpClass tests = new SetUpClass();
        tests.loader();
		
		driver = new ChromeDriver(options);
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.navigate().to(properties.getProperty("appURL"));
		driver.manage().window().maximize();
	}
	
	@Test(priority=1)
	public void loginTest() throws IOException {
		
		SetUpClass tests = new SetUpClass();
        tests.loader();
		
		HomePage hp = new HomePage(driver);
		hp.insertUsername(properties.getProperty("email"));
		hp.insertPassword(properties.getProperty("password"));
		hp.loginToThePage();
		
	}
}
