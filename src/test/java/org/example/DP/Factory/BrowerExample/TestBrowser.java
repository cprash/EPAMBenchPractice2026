package org.example.DP.Factory.BrowerExample;

import org.openqa.selenium.WebDriver;

public class TestBrowser {
    public static void main(String[] args) {
        BrowserDriver brwserDrvr = BrowserFactory.getDriver("Chrome");
        WebDriver driver = brwserDrvr.createDriver();
        driver.get("https://google.com");

        brwserDrvr = BrowserFactory.getDriver("Edge");
        driver = brwserDrvr.createDriver();
        driver.get("https://google.com");

        brwserDrvr = BrowserFactory.getDriver("Firefox");
        driver = brwserDrvr.createDriver();
        driver.get("https://google.com");
    }

}
