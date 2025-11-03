package org.fasttrackit.steps;

import net.serenitybdd.annotations.Step;
import org.fasttrackit.pages.CheckoutPage;
import org.junit.Assert;

public class CheckoutSteps extends BaseSteps{


    @Step
    public void selectTheCategory(){
        checkoutPage.selectTheCategory();
    }
    @Step
    public void selectTheSubcategory(){
        checkoutPage.selectTheSubcategory();
    }

    @Step
    public void selectItem(){
        checkoutPage.selectTheItem();
    }

    @Step
    public void addItemToCart(){
        checkoutPage.addItemToCart();
    }

    @Step
    public void clickCheckoutButton(){
        checkoutPage.clickTheCheckoutButton();
    }

    @Step
    public void confirmOrder(){
        checkoutPage.confirmOrder();
    }



    @Step
    public void verifyRedirectToLogin() {
        Assert.assertTrue("User was NOT redirected to login page!", getDriver().getCurrentUrl().contains("account/login"));
    }




}
