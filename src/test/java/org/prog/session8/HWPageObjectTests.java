package org.prog.session8;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.prog.session8.page.AlloPage;
import org.prog.session8.page.GooglePage;
import org.prog.session8.page.W3SchoolsPage;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class HWPageObjectTests {

    private WebDriver driver;
    private AlloPage alloPage;

    @BeforeSuite
    public void initWebDriver() {
        driver = new ChromeDriver();
        alloPage = new AlloPage(driver);
    }

    @Test
    public void myGoogleTest() {
        alloPage.loadPage();
        alloPage.searchForIphone();
        alloPage.confirmationOfSign();
    }


    @AfterSuite
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
