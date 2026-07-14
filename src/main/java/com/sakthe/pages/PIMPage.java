package com.sakthe.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PIMPage {

    WebDriver driver;

    public PIMPage(WebDriver driver) {
        this.driver = driver;
    }

    By pimMenu = By.xpath("//span[text()='PIM']");

    public void clickPIM() {
        driver.findElement(pimMenu).click();
    }

}