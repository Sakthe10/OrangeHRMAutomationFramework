package com.sakthe.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchEmployeePage {

    WebDriver driver;
    WebDriverWait wait;


    public SearchEmployeePage(WebDriver driver) {

        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }


    By employeeList = By.xpath("//a[text()='Employee List']");

    By employeeName = By.xpath("//input[@placeholder='Type for hints...']");

    By searchButton = By.xpath("//button[@type='submit']");

    By employeeRecord = By.xpath("//div[@class='oxd-table-body']//div[@role='row']");


    public void openEmployeeList() {

        wait.until(
        ExpectedConditions.elementToBeClickable(employeeList))
        .click();

    }


    public void searchEmployee(String name) {

        wait.until(
        ExpectedConditions.visibilityOfElementLocated(employeeName))
        .clear();

        driver.findElement(employeeName).sendKeys(name);

    }


    public void clickSearch() {

        wait.until(
        ExpectedConditions.elementToBeClickable(searchButton))
        .click();

    }


    public boolean isEmployeeDisplayed() {

        return wait.until(
        ExpectedConditions.visibilityOfElementLocated(employeeRecord))
        .isDisplayed();

    }

}