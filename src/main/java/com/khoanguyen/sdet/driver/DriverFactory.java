package com.khoanguyen.sdet.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public final class DriverFactory {
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverFactory() {}

    public static void initDriver(String browser, String gridUrl) {
        WebDriver webDriver;
        if (gridUrl != null && !gridUrl.isBlank()) {
            try {
                URL hub = new URL(gridUrl);
                if ("firefox".equalsIgnoreCase(browser)) {
                    webDriver = new RemoteWebDriver(hub, new FirefoxOptions());
                } else {
                    ChromeOptions options = new ChromeOptions();
                    options.addArguments("--headless=new", "--no-sandbox");
                    webDriver = new RemoteWebDriver(hub, options);
                }
            } catch (MalformedURLException e) {
                throw new IllegalArgumentException("Invalid SELENIUM_GRID_URL: " + gridUrl, e);
            }
        } else {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new", "--no-sandbox");
            webDriver = new ChromeDriver(options);
        }
        webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        DRIVER.set(webDriver);
    }

    public static WebDriver getDriver() {
        return DRIVER.get();
    }

    public static void quitDriver() {
        WebDriver webDriver = DRIVER.get();
        if (webDriver != null) {
            webDriver.quit();
            DRIVER.remove();
        }
    }
}
