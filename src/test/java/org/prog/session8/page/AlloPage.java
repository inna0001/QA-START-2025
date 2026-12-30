package org.prog.session8.page;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;


//TODO: add allo.ua page and move iphone search there
//TODO: confirm price has ₴ sign in it


public class AlloPage {

    private final WebDriver driver;

    public AlloPage(WebDriver driver) {
        this.driver = driver;
    }

    public void loadPage() {
        driver.get("https://allo.ua/");
    }



    public void searchForIphone() {
            WebElement search = driver.findElement(
                    By.xpath("//input[@id='search-form__input']")
            );
            search.sendKeys("Iphone16");
            search.sendKeys(Keys.ENTER);
        }
    public void confirmationOfSign() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        WebElement currency = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[@data-product-id='29743028']//span[@class='currency']")
                )
        );

        Assert.assertEquals(currency.getText(), "₴");

        System.out.println("Sign was found!!");
    }
    }

