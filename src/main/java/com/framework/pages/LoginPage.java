package com.framework.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    @FindBy(id="user-name")
    private WebElement username;

    @FindBy(id="password")
    private WebElement password;

    @FindBy(id="login-button")
    private WebElement loginBtn;

    @FindBy(css="[data-test='error']")
    private WebElement errorMessage;

    public void open() {
        driver.get("https://www.saucedemo.com");
    }

    public void login(String user, String pass) {
        username.sendKeys(user);
        password.sendKeys(pass);
        loginBtn.click();
    }

    public String getErrorMessage() {
        return errorMessage.getText();
    }
	
	

}
