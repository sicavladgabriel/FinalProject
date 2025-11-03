package org.fasttrackit.features;

import net.serenitybdd.annotations.Managed;
import net.serenitybdd.annotations.Steps;
import net.serenitybdd.junit.runners.SerenityRunner;
import org.fasttrackit.steps.AddToCartSteps;
import org.fasttrackit.steps.LoginSteps;
import org.fasttrackit.utils.Constants;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.WebDriver;


@RunWith(SerenityRunner.class)
public class AddToCartTest extends BaseTest {


    @Test
    public void addingItemToCart(){
        loginSteps.navigateToLoginPage();
        loginSteps.setUserEmail(Constants.USER_NAME);
        loginSteps.typePassword(Constants.USER_PASS);
        loginSteps.clickLogin();
        addToCartSteps.selectCategory();
        addToCartSteps.selectSubcategory();
        addToCartSteps.selectItem();
        addToCartSteps.clickOnAddToCartButton();


    }

    @Test
    public void removeItemsFromCart(){
        loginSteps.navigateToLoginPage();
        loginSteps.setUserEmail(Constants.USER_NAME);
        loginSteps.typePassword(Constants.USER_PASS);
        loginSteps.clickLogin();
        addToCartSteps.selectCategory();
        addToCartSteps.selectSubcategory();
        addToCartSteps.selectItem();
        addToCartSteps.addMoreItemsToCart("3");
        addToCartSteps.clickOnAddToCartButton();
        addToCartSteps.removeItemsFromCart();
        addToCartSteps.shoppingCartIsEmpty();

    }


    @Test
    public void addMoreItemsToCartAndCheckTotalAmountToBePaid(){
        loginSteps.navigateToLoginPage();
        loginSteps.setUserEmail(Constants.USER_NAME);
        loginSteps.typePassword(Constants.USER_PASS);
        loginSteps.clickLogin();
        addToCartSteps.selectCategory();
        addToCartSteps.selectSubcategory();
        addToCartSteps.selectItem();
        addToCartSteps.addMoreItemsToCart("3");
        addToCartSteps.clickOnAddToCartButton();
        addToCartSteps.expectedTotalAmount("$137.00");
        addToCartSteps.removeItemsFromCart();
    }









}
