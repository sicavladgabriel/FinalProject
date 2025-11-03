package org.fasttrackit.steps;

import net.serenitybdd.annotations.Step;

public class WishlistSteps extends BaseSteps{



    @Step
    public void navigateToWishlistPage(){
        wishlistPage.setNavigateToWishList();
    }

    @Step
    public void addItemToWishlist(){
        wishlistPage.addItemToWishlist();
    }

    @Step
    public void addToCartFromWishlistPage(){
        wishlistPage.setAddToCartItem();
    }

}
