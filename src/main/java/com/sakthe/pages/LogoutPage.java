package com.sakthe.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LogoutPage {

    WebDriver driver;
    WebDriverWait wait;

    public LogoutPage(WebDriver driver) {

        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }

    // Locators
    By profileMenu = By.xpath("//span[@class='oxd-userdropdown-tab']");

    By logoutButton = By.xpath("//a[text()='Logout']");

    By loginButton = By.xpath("//button[@type='submit']");

    // Click Profile Menu
    public void clickProfile() {

        wait.until(
                ExpectedConditions.elementToBeClickable(profileMenu))
                .click();

    }

    // Click Logout
    public void clickLogout() {

        wait.until(
                ExpectedConditions.elementToBeClickable(logoutButton))
                .click();

    }

    // Verify Login Page is Displayed
    public boolean isLoginPageDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(loginButton))
                .isDisplayed();

    }

}