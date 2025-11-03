package org.fasttrackit.features;

import org.fasttrackit.utils.Constants;
import org.fasttrackit.utils.Messages;
import org.junit.Test;

public class SearchTest extends BaseTest{


    @Test
    public void searchItemWithValidLogin(){
        loginSteps.navigateToLoginPage();
        loginSteps.setUserEmail(Constants.USER_NAME);
        loginSteps.typePassword(Constants.USER_PASS);
        loginSteps.clickLogin();
        searchSteps.searchItemOnSearchBar(Messages.ITEM);
        searchSteps.clickSearchButton();
        searchSteps.getItemName();

    }


    @Test
    public void searchItemAndAddToCart(){
        loginSteps.navigateToLoginPage();
        loginSteps.setUserEmail(Constants.USER_NAME);
        loginSteps.typePassword(Constants.USER_PASS);
        loginSteps.clickLogin();
        searchSteps.searchItemOnSearchBar(Messages.ITEM);
        searchSteps.clickSearchButton();
        addToCartSteps.clickOnAddToCartButton();
        addToCartSteps.expectedTotalAmount("$39.50");
        addToCartSteps.removeItemsFromCart();

    }

    @Test
    public void searchItemAddToCartAndCheckOut(){
        loginSteps.navigateToLoginPage();
        loginSteps.setUserEmail(Constants.USER_NAME);
        loginSteps.typePassword(Constants.USER_PASS);
        loginSteps.clickLogin();
        searchSteps.searchItemOnSearchBar(Messages.ITEM);
        searchSteps.clickSearchButton();
        addToCartSteps.clickOnAddToCartButton();
        checkoutSteps.clickCheckoutButton();
        checkoutSteps.confirmOrder();
    }

    @Test
    public void searchForNonExistingItem(){
        loginSteps.navigateToLoginPage();
        loginSteps.setUserEmail(Constants.USER_NAME);
        loginSteps.typePassword(Constants.USER_PASS);
        loginSteps.clickLogin();
        searchSteps.searchItemOnSearchBar("Iphone");
        searchSteps.clickSearchButton();
    }





}
