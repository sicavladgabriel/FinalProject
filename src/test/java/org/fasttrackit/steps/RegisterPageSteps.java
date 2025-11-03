package org.fasttrackit.steps;

import net.serenitybdd.annotations.Step;
import org.fasttrackit.utils.Constants;
import org.junit.Assert;

public class RegisterPageSteps extends BaseSteps{

    @Step
    public void clickOnRegisterAccountMenu(){
        registerPage.registerAccountMenu();
    }

    @Step
    public void continueToRegisterAccount(){
        registerPage.clickContinueButton();
    }

    @Step
    public void inputFirstName(String name){
        registerPage.inputFirstName(name);
    }

    @Step
    public void inputLastName(String name){
        registerPage.inputLasttName(name);
    }

    @Step
    public void inputEmail(String email){
        registerPage.inputEmail(email);
    }

    @Step
    public void inputAddress(String address){
        registerPage.inputAddress(address);
    }

    @Step
    public void inputCity(String city){
        registerPage.inputCity(city);
    }

    @Step
    public void selectRegion(String region){
        registerPage.selectRegion(region);
    }

    @Step
    public void inputZipCode(String code){
        registerPage.inputZipCode(code);
    }

    @Step
    public void selectCountry(String country){
        registerPage.selectCountry(country);
    }

    @Step
    public void inputLoginName(String name){
        registerPage.inputLoginName(name);
    }

    @Step
    public void inputPassword(String pass){
        registerPage.inputPassword(pass);
    }

    @Step
    public void inputConfirmPassword(String confirm){
        registerPage.inputConfirmPassword(confirm);
    }

    @Step
    public void newsletterSubscription(){
        registerPage.newsLetterSubscription();
    }

    @Step
    public void agreeToPolicy(){
        registerPage.checkPolicy();
    }

    @Step
    public void clickContinueButton(){
        registerPage.pressContinueButton();
    }








}
