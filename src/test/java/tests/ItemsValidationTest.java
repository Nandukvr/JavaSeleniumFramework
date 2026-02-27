package tests;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;


import com.framework.pages.CartPage;
import com.framework.pages.InventoryPage;
import com.framework.pages.LoginPage;

import utils.DriverManager;

public class ItemsValidationTest {
	@Test
	public void addProductsToCartTest() {
	    LoginPage login = new LoginPage();
	    login.open();
	    login.login("standard_user", "secret_sauce");

	    InventoryPage inventory = new InventoryPage();
	    inventory.addItemByName("Sauce Labs Backpack");
	    inventory.addItemByName("Sauce Labs Bike Light");

	    DriverManager.getDriver().findElement(By.className("shopping_cart_link")).click();

	    CartPage cart = new CartPage();
	    Assert.assertEquals(cart.getItemCount(), 2);
	}
	
	@Test
	public void sortPriceLowToHighTest() {
	    LoginPage login = new LoginPage();
	    login.open();
	    login.login("standard_user", "secret_sauce");

	    InventoryPage inventory = new InventoryPage();
	    inventory.sortBy("lohi");

	    List<Double> prices = inventory.getProductPrices();
	    List<Double> sorted = new ArrayList<>(prices);
	    Collections.sort(sorted);

	    Assert.assertEquals(prices, sorted);
	}

}
