package com.unac.pages;

import com.unac.actions.Action;

import net.thucydides.core.annotations.DefaultUrl;
import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.By;

@DefaultUrl("https://demo.guru99.com/V4/")

public class LoginPage extends PageObject {
    By username = By.name("uid");
    By password = By.name("password");
    By btnLogin = By.name("btnLogin");
    //By getUsername = By.xpath("//input[@name='uid']");
    // En chrome = //*[text()="algo"]

    public void navegateTo(String url){
        Action.navegateUrl(getDriver(),url);
    }

    public void login(String strUsername, String strPassword){
        Action.sendData(getDriver(),username, strUsername);
        Action.sendData(getDriver(),password,strPassword);
        Action.clickElement(getDriver(),btnLogin);
    }


}
