package testexecution;

import org.testng.Assert;
import org.testng.annotations.Test;

import generic.BasePage;

public class TestCase_01 extends BasePage {
	@Test
	public void verifyDashboard()
	{
		String Expected_Result="DashBoard";
		String actual_result= dp.getDashboard().getText();
		Assert.assertEquals(actual_result, Expected_Result);
		System.out.println("Dashboard verified");
	}

}
