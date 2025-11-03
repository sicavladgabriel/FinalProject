package org.fasttrackit.features;

import org.fasttrackit.utils.Constants;
import org.junit.Test;

public class CheckoutTest extends BaseTest{


    @Test
    public void checkoutItem(){
        loginSteps.navigateToLoginPage();
        loginSteps.setUserEmail(Constants.USER_NAME);
        loginSteps.typePassword(Constants.USER_PASS);
        loginSteps.clickLogin();
        checkoutSteps.selectTheCategory();
        checkoutSteps.selectTheSubcategory();
        checkoutSteps.selectItem();
        checkoutSteps.addItemToCart();
        checkoutSteps.clickCheckoutButton();
        checkoutSteps.confirmOrder();

    }

    @Test
    public void checkoutWithoutLoginIn(){
        checkoutSteps.selectTheCategory();
        checkoutSteps.selectTheSubcategory();
        checkoutSteps.selectItem();
        checkoutSteps.addItemToCart();
        checkoutSteps.clickCheckoutButton();
        checkoutSteps.verifyRedirectToLogin();

    }



}
