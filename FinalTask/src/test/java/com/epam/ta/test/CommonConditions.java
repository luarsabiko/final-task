package com.epam.ta.test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.chrome.ChromeOptions;

public class CommonConditions {

    protected WebDriver driver;
    protected static final String USER_NAME = "standard_user";
    protected static final String USER_PASSWORD = "secret_sauce";


    @BeforeMethod()
    public void setUp() {
        System.setProperty("webdriver.chrome.driver",
                "C:\\Users\\sbber\\.cache\\selenium\\chromedriver\\win64\\138.0.7204.92\\chromedriver.exe");

        ChromeOptions options = new ChromeOptions();
        options.setBinary("C:\\Users\\sbber\\.cache\\selenium\\chrome\\win64\\138.0.7204.92\\chrome.exe");
        options.addArguments("--password-store=basic");
        options.addArguments("--disable-features=PasswordLeakDetection");
        options.addArguments("--disable-save-password-bubble");
        options.setExperimentalOption("prefs", java.util.Map.of(
                "credentials_enable_service", false,
                "profile.password_manager_enabled", false,
                "profile.password_manager_leak_detection", false
        ));

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
    }

    @AfterMethod(alwaysRun = true)
    public void stopBrowser()
    {
        driver.quit();
    }
}
