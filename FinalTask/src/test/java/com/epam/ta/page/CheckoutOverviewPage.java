package com.epam.ta.page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutOverviewPage extends AbstractPage {

    private final String BASE_URL = "https://www.saucedemo.com/checkout-step-two.html";

    @FindBy(css = "#finish")
    private WebElement buttonFinish;

    public CheckoutOverviewPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(this.driver, this);
    }

    @Override
    public CheckoutOverviewPage openPage() {
        driver.navigate().to(BASE_URL);
        return this;
    }

    public CheckoutCompletePage finishCheckout() {
        buttonFinish.click();
        return new CheckoutCompletePage(driver);
    }
}