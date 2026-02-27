package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.framework.pages.CartPage;
import com.framework.pages.CheckoutPage;
import com.framework.pages.InventoryPage;
import com.framework.pages.LoginPage;

import utils.DriverManager;

public class CheckOutPageTest {
	
	@Test
	public void checkoutHappyPathTest() {

	    LoginPage login = new LoginPage();
	    login.open();
	    login.login("standard_user", "secret_sauce");

	    InventoryPage inventory = new InventoryPage();
	    inventory.addItemByName("Sauce Labs Backpack");

	    DriverManager.getDriver().findElement(By.className("shopping_cart_link")).click();

	    CartPage cart = new CartPage();
	    cart.clickCheckout();

	    CheckoutPage checkout = new CheckoutPage();
	    checkout.enterDetails("Vishnu","QA","524001");

	    Assert.assertTrue(checkout.isOverviewDisplayed());
	}

}
