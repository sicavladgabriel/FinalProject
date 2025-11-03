package org.fasttrackit.features;

import org.fasttrackit.utils.Constants;
import org.fasttrackit.utils.Messages;
import org.junit.Test;

public class WishlistTest extends BaseTest{




    @Test
    public void addItemToWishlist(){
        loginSteps.navigateToLoginPage();
        loginSteps.setUserEmail(Constants.USER_NAME);
        loginSteps.typePassword(Constants.USER_PASS);
        loginSteps.clickLogin();
        searchSteps.searchItemOnSearchBar("Acqua Di Gio Pour Homme");
        searchSteps.clickSearchButton();
        wishlistSteps.addItemToWishlist();
        loginSteps.goToAccount();
        wishlistSteps.navigateToWishlistPage();
    }

    @Test
    public void addItemToWishlistAndToCart(){
        loginSteps.navigateToLoginPage();
        loginSteps.setUserEmail(Constants.USER_NAME);
        loginSteps.typePassword(Constants.USER_PASS);
        loginSteps.clickLogin();
        searchSteps.searchItemOnSearchBar("Acqua Di Gio Pour Homme");
        searchSteps.clickSearchButton();
        wishlistSteps.addItemToWishlist();
        loginSteps.goToAccount();
        wishlistSteps.navigateToWishlistPage();
        wishlistSteps.addToCartFromWishlistPage();
        addToCartSteps.clickOnAddToCartButton();
    }


    @Test
    public void addItemToWishlistAndToCartAndCheckout(){
        loginSteps.navigateToLoginPage();
        loginSteps.setUserEmail(Constants.USER_NAME);
        loginSteps.typePassword(Constants.USER_PASS);
        loginSteps.clickLogin();
        searchSteps.searchItemOnSearchBar("Acqua Di Gio Pour Homme");
        searchSteps.clickSearchButton();
        wishlistSteps.addItemToWishlist();
        loginSteps.goToAccount();
        wishlistSteps.navigateToWishlistPage();
        wishlistSteps.addToCartFromWishlistPage();
        addToCartSteps.clickOnAddToCartButton();
        checkoutSteps.clickCheckoutButton();
        checkoutSteps.confirmOrder();

    }




}
