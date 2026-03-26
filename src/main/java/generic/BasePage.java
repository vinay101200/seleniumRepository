package generic;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import pageLayers.AddEmployeePage;
import pageLayers.DashBoardPage;
import pageLayers.LoginPage;

public class BasePage {
	
	public WebDriver driver;
	public DashBoardPage dp;
	public LoginPage lp;
	public AddEmployeePage aep;
	
	//@BeforeMethod
	
	public void setUp() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		lp=new LoginPage(driver);
		dp=new DashBoardPage(driver);
		aep=new AddEmployeePage(driver);
		lp.enterUsername("Admin");
		lp.enterPassword("admin123");
		lp.clickLogin();
	}
	
	//@AfterMethods
	public void tearDown() {
		
		dp.clickOptions();
		dp.clickLogout();
		driver.quit();
	}
	
	
	
}
