package pageLayers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class DashBoardPage {
	
	private By dashboard=By.xpath("//h6[.='Dashboard']");
	private By profileOptions=By.xpath("//span[@class='oxd-userdropdown-tab']");
	private By logout=By.xpath("//a[.='Logout']");
	private WebDriver driver;
	
	public DashBoardPage(WebDriver driver) {
		this.driver=driver;
	}
	public WebElement getDashboard() {
		WebElement dashboardElement=driver.findElement(dashboard);
		return dashboardElement;
		
	}
	public void clickOptions() {
		driver.findElement(profileOptions).click();
	}
	public void clickLogout() {
		driver.findElement(logout).click();

    }
	
}

