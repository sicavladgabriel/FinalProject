package org.fasttrackit.steps;

import net.serenitybdd.annotations.Step;
import net.thucydides.core.steps.ScenarioSteps;
import org.fasttrackit.pages.AccountPage;
import org.fasttrackit.pages.HomePage;
import org.fasttrackit.pages.LoginPage;
import org.fasttrackit.utils.Messages;
import org.junit.Assert;

import static org.junit.Assert.assertEquals;

public class AddToCartSteps extends BaseSteps {

    @Step
    public void selectCategory(){
        addToCartPage.selectTheCategory();
    }
    @Step
    public void selectSubcategory(){
        addToCartPage.selectTheSubcategory();
    }

    @Step
    public void selectItem(){
        addToCartPage.selectTheItem();
    }

    @Step
    public void clickOnAddToCartButton(){
        addToCartPage.addItemToCart();
    }

    @Step
    public void addMoreItemsToCart(String quantity){
        addToCartPage.insertQuatityIntoCart(quantity);
    }

    @Step
    public void expectedTotalAmount(String expectedTotalAmount){
        String actualTotalAmount = addToCartPage.totalAmountInCart();
        assertEquals(actualTotalAmount, expectedTotalAmount);
    }

    @Step
    public void removeItemsFromCart(){
        addToCartPage.removeItemFromCart();

    }

    @Step
    public void shoppingCartIsEmpty(){
        Assert.assertEquals(Messages.SHOPPING_CART_TEXT,addToCartPage.shoppingCartText());
    }


}
