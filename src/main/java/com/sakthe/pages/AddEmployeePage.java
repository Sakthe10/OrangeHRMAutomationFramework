package com.sakthe.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.time.Duration;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddEmployeePage {

    WebDriver driver;

    public AddEmployeePage(WebDriver driver) {
        this.driver = driver;
    }

    By addEmployeeButton = By.xpath("//a[text()='Add Employee']");

    By firstName = By.name("firstName");

    By lastName = By.name("lastName");

    By saveButton = By.xpath("//button[@type='submit']");

    public void clickAddEmployee() {
        driver.findElement(addEmployeeButton).click();
    }

    public void enterFirstName(String fname) {
        driver.findElement(firstName).sendKeys(fname);
    }

    public void enterLastName(String lname) {
        driver.findElement(lastName).sendKeys(lname);
    }

    public void clickSave() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(saveButton));

        driver.findElement(saveButton).click();
    }
    
    public void addEmployee(String fname, String lname) {

        clickAddEmployee();

        enterFirstName(fname);

        enterLastName(lname);

        clickSave();

    }

}