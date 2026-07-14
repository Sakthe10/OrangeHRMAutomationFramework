package com.sakthe.tests;

import org.testng.annotations.Test;

import com.sakthe.base.BaseClass;
import com.sakthe.pages.AddEmployeePage;
import com.sakthe.pages.LoginPage;
import com.sakthe.pages.PIMPage;
import com.sakthe.utilities.ScreenshotUtil;

public class AddEmployeeTest extends BaseClass {

    @Test
    public void verifyAddEmployee() throws InterruptedException {

        launchBrowser();

        LoginPage login = new LoginPage(driver);

        login.login("Admin", "admin123");

        Thread.sleep(3000);

        PIMPage pim = new PIMPage(driver);

        pim.clickPIM();

        Thread.sleep(3000);

        AddEmployeePage employee = new AddEmployeePage(driver);

        employee.addEmployee("Sakthe", "KB");

        Thread.sleep(5000);
        
        ScreenshotUtil.captureScreenshot(driver, "AddEmployeeSuccess");

        closeBrowser();

    }

}