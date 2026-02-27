package com.framework.pages;



import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import java.util.List;
import java.util.stream.Collectors;

public class InventoryPage extends BasePage {

    @FindBy(className="inventory_item_name")
    private List<WebElement> productNames;

    @FindBy(className="inventory_item_price")
    private List<WebElement> prices;

    @FindBy(className="product_sort_container")
    private WebElement sortDropdown;

    public String getPageTitle() {
        return driver.getTitle();
    }

    public void addItemByName(String name) {
        driver.findElement(By.xpath("//div[text()='"+name+"']/ancestor::div[@class='inventory_item']//button")).click();
    }

    public void sortBy(String value) {
        sortDropdown.sendKeys(value);
    }

    public List<Double> getProductPrices() {
        return prices.stream()
                .map(p -> Double.parseDouble(p.getText().replace("$","")))
                .collect(Collectors.toList());
    }
}
