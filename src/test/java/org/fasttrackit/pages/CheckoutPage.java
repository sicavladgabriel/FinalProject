package org.fasttrackit.pages;

import com.fasterxml.jackson.databind.ser.Serializers;
import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.WebElementFacade;

public class CheckoutPage extends BasePage {


    @FindBy(xpath = "//*[@id='categorymenu']/nav/ul/li[6]/a")
    private WebElementFacade selectTheCategory;

    @FindBy(linkText = "Body & Shower")
    private WebElementFacade selectSubCategory;

    @FindBy(css = "a.prdocutname[title='Lancome Slimissime 360 Slimming Activating Concentrate Unisex Treatment']")
    private WebElementFacade selectTheItem;

    @FindBy(css = "a[class='cart']")
    private WebElementFacade clickAddToCartButton;

    @FindBy(id="cart_checkout1")
    private WebElementFacade clickOnCheckoutButton;

    @FindBy(id = "checkout_btn")
    private WebElementFacade clickConfirmOrder;



    public void selectTheCategory(){
        clickOn(selectTheCategory);
    }

    public void selectTheSubcategory(){
        clickOn(selectSubCategory);
    }

    public void selectTheItem(){
        clickOn(selectTheItem);
    }

    public void addItemToCart(){
        clickOn(clickAddToCartButton);
    }

    public void clickTheCheckoutButton(){
        clickOn(clickOnCheckoutButton);
    }

    public void confirmOrder(){
        clickOn(clickConfirmOrder);
    }




}
