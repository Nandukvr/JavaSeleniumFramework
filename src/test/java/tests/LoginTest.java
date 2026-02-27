package tests;

import org.testng.annotations.Test;

import com.aventstack.extentreports.util.Assert;
import com.framework.pages.InventoryPage;
import com.framework.pages.LoginPage;
import org.testng.asserts.*;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(com.framework.listeners.ListenerClass.class)

public class LoginTest extends BaseTest {
	
	@Test
	public void validLoginTest() {
	    test = extent.createTest("Valid Login");

	    LoginPage login = new LoginPage();
	    login.open();
	    login.login("standard_user", "secret_sauce");

	    InventoryPage inventory = new InventoryPage();
	    Assert assert1 = new Assert();
		assert1.equals(inventory.getPageTitle().contains("Swag"));
	}

}
