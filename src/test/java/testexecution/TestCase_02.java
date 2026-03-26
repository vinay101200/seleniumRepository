package testexecution;

import org.testng.annotations.Test;

import generic.BasePage;

public class TestCase_02 extends BasePage{
	@Test
	public void addEmployee()
	{
		aep.clickAddEmp();
		aep.enterFirstName("aiden");
		aep.enterLastName("smith");
		aep.clickSave();
		
	}

}
