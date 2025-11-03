package org.fasttrackit.steps;

import net.serenitybdd.annotations.Step;
import org.fasttrackit.utils.Constants;
import org.fasttrackit.utils.Messages;
import org.junit.Assert;


public class LoginSteps extends BaseSteps {


    @Step
    public void navigateToLoginPage(){
        homePage.clickOnAccountButton();
    }

    @Step
    public void setUserEmail(String email){
    loginPage.setUsernameField(email);
    }
    @Step
    public void typePassword(String password) {
        loginPage.setPasswordfield(password);
    }

    @Step
    public void clickLogin() {
        loginPage.clickLoginButton();
    }

    @Step
    public void goToAccount(){
        loginPage.clickOnAccount();
    }

    @Step
    public void logOff(){
        loginPage.clickOnlogOffButton();
    }

    @Step
    public void welcomeText(){
        Assert.assertTrue("Welcome message not displayed",homePage.isWelcomeMessageDisplayed());
    }

    @Step
    public void checkIncorrectLogin(){
        Assert.assertEquals(Messages.INCORRECT_LOGIN_TEXT,loginPage.getErrorIncorrectLoginText());
    }

    @Step
    public void loggedOffMessage(){
        Assert.assertEquals(Messages.SUCCESFULLY_LOGGEDOFF_TEXT,loginPage.succesfullyLoggedOutMessage());
    }

    @Step
    public void forgotPasswordButton(){
        loginPage.clickforgotPassword();
    }

    @Step
    public void inputLoginName(String name){
        loginPage.inputLoginName(name);
    }

    @Step
    public void inputEmailAddress(String email){
        loginPage.inputEmailAddress(email);
    }

    @Step
    public void pressToSendRequestPasswordChange(){
        loginPage.sendRequest();
    }

    @Step
    public void requestSuccessfullySentForPasswordChange(){
        Assert.assertEquals(Messages.RESET_LINK_SENT,loginPage.passwordRequestSent());
    }





}
