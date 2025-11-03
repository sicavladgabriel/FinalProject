package org.fasttrackit.pages;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.JavascriptExecutor;

public class AddToCartPage extends PageObject {

    @FindBy(xpath = "//*[@id='categorymenu']/nav/ul/li[5]/a")
    private WebElementFacade selectCategory;

    @FindBy(linkText = "Men")
    private WebElementFacade selectSubcategory;

    @FindBy(css = "a.prdocutname[title='Acqua Di Gio Pour Homme']")
    private WebElementFacade selectItem;

    @FindBy(css = "a[class='cart']")
    private WebElementFacade addToCart;

    @FindBy(id="product_quantity")
    private WebElementFacade insertQuantity;

    @FindBy(css="span[class='bold totalamout']")
    private WebElementFacade totalAmount;

    @FindBy(css = "a[class='btn btn-sm btn-default'")
    private WebElementFacade removeItemFromCart;

    @FindBy(css ="div.contentpanel")
    private WebElementFacade shoppingCartEmpty;



    public void selectTheCategory(){
        clickOn(selectCategory);
    }

    public void selectTheSubcategory(){
        clickOn(selectSubcategory);
    }

    public void selectTheItem(){
        clickOn(selectItem);
    }

    public void addItemToCart(){
        clickOn(addToCart);
    }

    public void insertQuatityIntoCart(String quantity){
        typeInto(insertQuantity,quantity);
    }

    public String totalAmountInCart(){
       return totalAmount.getText().trim();
    }

    public void removeItemFromCart(){
        clickOn(removeItemFromCart);
    }

    public String shoppingCartText(){
        return shoppingCartEmpty.getText().replace("Continue","").trim();
    }


}
