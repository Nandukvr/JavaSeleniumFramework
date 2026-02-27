package com.framework.pages;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

	public class CheckoutPage extends BasePage {

	    @FindBy(id="first-name")
	    WebElement firstName;

	    @FindBy(id="last-name")
	    WebElement lastName;

	    @FindBy(id="postal-code")
	    WebElement postalCode;

	    @FindBy(id="continue")
	    WebElement continueBtn;

	    @FindBy(className="summary_info")
	    WebElement overviewSection;

	    public void enterDetails(String f, String l, String p) {
	        firstName.sendKeys(f);
	        lastName.sendKeys(l);
	        postalCode.sendKeys(p);
	        continueBtn.click();
	    }

	    public boolean isOverviewDisplayed() {
	        return overviewSection.isDisplayed();
	    }
	}

