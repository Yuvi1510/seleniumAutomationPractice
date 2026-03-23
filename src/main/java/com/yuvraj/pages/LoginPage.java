package com.yuvraj.pages;

import com.yuvraj.base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage{
    private WebDriver driver;

    @FindBy(id="Email")
    WebElement usernameInput;

    @FindBy(id="Password")
    WebElement passwordElement;

    @FindBy(xpath = "//*[@id=\"main\"]/div/section/div/div[2]/div[1]/div/form/div[3]/button")
    WebElement loginButton;

    public LoginPage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void enterUsername(String email){
        usernameInput.sendKeys(email);
    }

    public void enterPassword(String pw){
        passwordElement.sendKeys(pw);
    }

    public void clickLogin(){

        loginButton.click();
    }
}
