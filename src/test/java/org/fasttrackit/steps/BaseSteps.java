package org.fasttrackit.steps;

import net.serenitybdd.annotations.Step;
import net.thucydides.core.steps.ScenarioSteps;
import org.fasttrackit.pages.*;

public class BaseSteps extends ScenarioSteps {

    protected AccountPage accountPage;
    protected HomePage homePage;
    protected LoginPage loginPage;
    protected AddToCartPage addToCartPage;
    protected CheckoutPage checkoutPage;
    protected RegisterPage registerPage;
    protected SearchPage searchPage;
    protected ContactUsPage contactUsPage;
    protected WishlistPage wishlistPage;

    @Step
    public void clickOnCart(){
        homePage.clickOnMenuCartButton();
    }



}
