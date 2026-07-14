package com.sakthe.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.sakthe.base.BaseClass;
import com.sakthe.pages.LoginPage;
import com.sakthe.pages.LogoutPage;
import com.sakthe.utilities.ScreenshotUtil;

public class LogoutTest extends BaseClass {

    @Test
    public void verifyLogout() throws InterruptedException {

        launchBrowser();

        LoginPage login = new LoginPage(driver);
        login.login("Admin", "admin123");

        Thread.sleep(3000);

        LogoutPage logout = new LogoutPage(driver);

        logout.clickProfile();

        Thread.sleep(2000);

        logout.clickLogout();

        Thread.sleep(3000);

        Assert.assertTrue(logout.isLoginPageDisplayed(),
                "Logout Failed!");

        ScreenshotUtil.captureScreenshot(driver, "LogoutSuccess");

         closeBrowser();

    }

}