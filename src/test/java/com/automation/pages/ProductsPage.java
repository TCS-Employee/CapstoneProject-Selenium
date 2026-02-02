package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By productsLink = By.xpath("//a[@href='/products']");
    private By searchBox = By.id("search_product");
    private By searchButton = By.id("submit_search");
    private By firstProductCard =
            By.xpath("(//div[@class='product-image-wrapper'])[1]");
    private By addToCartButton =
            By.xpath("(//a[contains(text(),'Add to cart')])[1]");
    private By viewCartButton =
            By.xpath("//u[contains(text(),'View Cart')]");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openProductsPage() {
        wait.until(ExpectedConditions.elementToBeClickable(productsLink)).click();
    }

    public void searchProduct(String product) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox))
                .sendKeys(product);
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
    }

    public void addFirstProductToCart() {

        WebElement product =
                wait.until(ExpectedConditions.visibilityOfElementLocated(firstProductCard));

        Actions actions = new Actions(driver);
        actions.moveToElement(product).perform();

        WebElement addToCart =
                wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));

        addToCart.click();
    }

    public void clickViewCart() {
        wait.until(ExpectedConditions.elementToBeClickable(viewCartButton)).click();
    }
}
