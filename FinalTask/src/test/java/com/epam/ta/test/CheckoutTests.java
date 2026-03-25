package com.epam.ta.test;

import com.epam.ta.page.CartPage;
import com.epam.ta.page.LoginPage;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;

public class CheckoutTests extends CommonConditions {

    private static final String FIRST_NAME = "Saba";
    private static final String LAST_NAME = "Beridze";
    private static final String ZIP_CODE = "12345";

    @Test
    @Parameters("productName")
    public void userCanCompleteCheckout(String productName) {
        CartPage cartPage = new LoginPage(driver)
                .openPage()
                .login(USER_NAME, USER_PASSWORD)
                .addProductToCart(productName)
                .goToCart();

        assertThat(cartPage.isItemInCart(productName), is(true));

        String successMessage = cartPage
                .proceedToCheckout()
                .fillInfoAndContinue(FIRST_NAME, LAST_NAME, ZIP_CODE)
                .finishCheckout()
                .getSuccessMessage();

        assertThat(successMessage, is(equalTo("Thank you for your order!")));
    }
}