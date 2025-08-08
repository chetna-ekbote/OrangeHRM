package orangeHRM_scenario2;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Scenario2_Test extends Base_SetUp{
	@Test
	public void Scenario2_Admin() {
		test = report.createTest("HRM Scenario2 admin page feature");

		HRM_Scenario2LoginPage LOGIN = new  HRM_Scenario2LoginPage(d1);
		LOGIN.HRM_login("Admin", "admin123");
		test.pass("Login succesfully");


		HRM_Scenario2AdminPage admin = new  HRM_Scenario2AdminPage(d1);
		System.out.println(admin.getSideMenuOptions());
		Assert.assertEquals(admin.getSideMenuOptions(), 12);
		test.pass("Verified 12 side menu options");

		admin.ClickAdmin();
		Assert.assertTrue(admin.AdminPageValidation());
		test.pass("Clecked on Admin");

		admin.searchByUsername("Admin");
		String Record = admin.GetRecord();
		System.out.println("Search by username record" + Record);
		Assert.assertTrue(admin.isResultPresent());
		test.pass("Search by username successful");
		d1.navigate().refresh();

		admin.searchByUserRole();
		String Recordtext = admin.GetRecord();
		System.out.println("Search by role record" + Recordtext);
		Assert.assertTrue(admin.isResultPresent());
		test.pass("Search by role successful");
		d1.navigate().refresh();

		admin.SearchByStatus();
		String Recordtext1 = admin.GetRecord();
		System.out.println("Search by status record" + Recordtext1);
		Assert.assertTrue(admin.isResultPresent());
		test.pass("Search by status successful");
		d1.navigate().refresh();


	}
}
