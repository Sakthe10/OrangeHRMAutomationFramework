package com.sakthe.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.sakthe.base.BaseClass;
import com.sakthe.pages.AddEmployeePage;
import com.sakthe.pages.LoginPage;
import com.sakthe.pages.PIMPage;
import com.sakthe.pages.SearchEmployeePage;
import com.sakthe.utilities.ScreenshotUtil;

public class SearchEmployeeTest extends BaseClass {

    @Test
    public void verifySearchEmployee() throws Exception {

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

        SearchEmployeePage search = new SearchEmployeePage(driver);

        search.openEmployeeList();

        Thread.sleep(3000);

        search.searchEmployee("Sakthe");

        search.clickSearch();

        Thread.sleep(3000);

        Assert.assertTrue(search.isEmployeeDisplayed());

        ScreenshotUtil.captureScreenshot(driver, "SearchEmployee");

         closeBrowser();
    }
}