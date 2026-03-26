package com.epam.ta.test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.chrome.ChromeOptions;
import com.epam.ta.driver.DriverSingleton;

public class CommonConditions {

    protected WebDriver driver;
    protected static final String USER_NAME = "standard_user";
    protected static final String USER_PASSWORD = "secret_sauce";


    @BeforeMethod()
    public void setUp() {
        driver = DriverSingleton.getDriver();
    }

    @AfterMethod(alwaysRun = true)
    public void stopBrowser() {
        DriverSingleton.closeDriver();
    }
}