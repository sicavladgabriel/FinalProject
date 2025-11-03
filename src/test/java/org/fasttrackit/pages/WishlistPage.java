package org.fasttrackit.pages;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.WebElementFacade;

public class WishlistPage extends BasePage{

    @FindBy(linkText = "My wish list")
    private WebElementFacade navigateToWishList;

    @FindBy(css = "a.wishlist_add")
    private WebElementFacade addToWishlist;

    @FindBy(css = "a.btn.btn-sm.btn-primary[href*='product_id=80']")
    private WebElementFacade addToCartItem;

    public void setNavigateToWishList(){
        clickOn(navigateToWishList);
    }

    public void addItemToWishlist(){
        addToWishlist.waitUntilClickable().click();
    }

    public void setAddToCartItem(){
        clickOn(addToCartItem);
    }



}
