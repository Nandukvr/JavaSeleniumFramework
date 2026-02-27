package com.framework.pages;



import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import java.util.List;

public class CartPage extends BasePage {

    @FindBy(className="inventory_item_name")
    private List<WebElement> cartItems;

    @FindBy(className="inventory_item_price")
    private List<WebElement> prices;

    @FindBy(id="checkout")
    private WebElement checkoutBtn;

    public int getItemCount() {
        return cartItems.size();
    }

    public void clickCheckout() {
        checkoutBtn.click();
    }
}
