package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By signupLoginLink = By.xpath("//a[contains(text(),'Signup / Login')]");
    private By productsLink = By.xpath("//a[text()=' Products']");

    // Constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Actions
    public void openHomePage() {
        driver.get("https://automationexercise.com/");
    }

    public void clickSignupLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(signupLoginLink)).click();
    }

    public void clickProducts() {
        wait.until(ExpectedConditions.elementToBeClickable(productsLink)).click();
    }
}
