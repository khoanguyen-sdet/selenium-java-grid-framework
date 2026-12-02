package com.khoanguyen.sdet.tests;

import com.khoanguyen.sdet.driver.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest {

    @BeforeMethod
    public void setUp() {
        String browser = System.getProperty("browser", "chrome");
        String gridUrl = System.getProperty("gridUrl", "");
        DriverFactory.initDriver(browser, gridUrl);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }

    @Test(description = "Verify standard user can sign in via Selenium 4")
    public void shouldLoginSuccessfully() {
        WebDriver driver = DriverFactory.getDriver();
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.cssSelector("[data-test='username']")).sendKeys("standard_user");
        driver.findElement(By.cssSelector("[data-test='password']")).sendKeys("secret_sauce");
        driver.findElement(By.cssSelector("[data-test='login-button']")).click();

        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"),
                "Expected redirect to inventory page after login");
    }
}
