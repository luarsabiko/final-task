package com.epam.ta.page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class InventoryPage extends AbstractPage {

    private final String BASE_URL = "https://www.saucedemo.com/inventory.html";

    @FindBy(css = ".inventory_container")
    private WebElement inventoryContainer;

    @FindBy(css = ".shopping_cart_link")
    private WebElement cartLink;

    public InventoryPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(this.driver, this);
        new WebDriverWait(driver, Duration.ofSeconds(WAIT_TIMEOUT_SECONDS))
                .until(ExpectedConditions.visibilityOf(inventoryContainer));
    }

    @Override
    public InventoryPage openPage() {
        driver.navigate().to(BASE_URL);
        return this;
    }

    public InventoryPage addProductToCart(String productName) {
        String buttonId = "add-to-cart-" + productName.toLowerCase().replace(" ", "-");
        driver.findElement(By.id(buttonId)).click();
        return this;
    }

    public CartPage goToCart() {
        cartLink.click();
        return new CartPage(driver);
    }
}