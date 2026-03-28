package com.epam.ta.test;

import com.epam.ta.page.CartPage;
import com.epam.ta.page.LoginPage;
import com.epam.ta.page.CheckoutOverviewPage;
import com.epam.ta.model.User;
import com.epam.ta.service.UserCreator;


import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;

public class CheckoutTests extends CommonConditions {

    private static final String FIRST_NAME = "Saba";
    private static final String LAST_NAME = "Beridze";
    private static final String ZIP_CODE = "12345";

    private final User user = UserCreator.withCredentialsFromProperty();

    @Test
    @Parameters("productName")
    public void userCanCompleteCheckout(String productName) {
        CartPage cartPage = new LoginPage(driver)
                .openPage()
                .login(user)
                .addProductToCart(productName)
                .goToCart();

        assertThat(cartPage.areItemsInCart(productName), is(true));

        String successMessage = cartPage
                .proceedToCheckout()
                .fillInfoAndContinue(FIRST_NAME, LAST_NAME, ZIP_CODE)
                .finishCheckout()
                .getSuccessMessage();

        assertThat(successMessage, is(equalTo("Thank you for your order!")));
    }

    @Test
    @Parameters({"productName", "productName2"})
    public void userCanComparePricesOnMultipleItems (String productName, String productName2 ){
        CartPage cartPage = new LoginPage(driver)
                .openPage()
                .login(user)
                .addProductToCart(productName)
                .addProductToCart(productName2)
                .goToCart();

        assertThat(cartPage.areItemsInCart(productName, productName2), is(true));

        CheckoutOverviewPage overviewPage = cartPage.proceedToCheckout()
                .fillInfoAndContinue(FIRST_NAME, LAST_NAME, ZIP_CODE);

        assertThat(overviewPage.getSubtotal(), is(equalTo(overviewPage.sumItemPrices())));

        String successMessage = overviewPage.finishCheckout()
                .getSuccessMessage();

        assertThat(successMessage, is(equalTo("Thank you for your order!")));

    }

}