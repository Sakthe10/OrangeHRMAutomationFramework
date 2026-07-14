package com.sakthe.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.sakthe.base.BaseClass;
import com.sakthe.pages.DashboardPage;
import com.sakthe.pages.LoginPage;

public class LoginTest extends BaseClass {

    @Test
    public void verifyLogin() throws InterruptedException {

        launchBrowser();

        LoginPage login = new LoginPage(driver);

        login.login("Admin", "admin123");

        Thread.sleep(3000);

        DashboardPage dashboard = new DashboardPage(driver);

        Assert.assertTrue(dashboard.verifyDashboard());

        System.out.println("Login Successful");

        closeBrowser();   // Keep this commented while developing
    }
}