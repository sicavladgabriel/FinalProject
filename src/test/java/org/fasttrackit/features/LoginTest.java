package org.fasttrackit.features;



import net.serenitybdd.annotations.Managed;
import net.serenitybdd.annotations.Steps;
import net.serenitybdd.junit.runners.SerenityRunner;
import org.fasttrackit.steps.LoginSteps;
import org.fasttrackit.utils.Constants;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.WebDriver;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.Assert.assertTrue;

@RunWith(SerenityRunner.class)
public class LoginTest extends BaseTest {




    @Test
    public void loginWithValidCredentials() {
        loginSteps.navigateToLoginPage();
        loginSteps.setUserEmail(Constants.USER_NAME);
        loginSteps.typePassword(Constants.USER_PASS);
        loginSteps.clickLogin();
        loginSteps.welcomeText();
    }


    @Test
    public void loginWithValidCredentialsAndLogout(){
        loginSteps.navigateToLoginPage();
        loginSteps.setUserEmail(Constants.USER_NAME);
        loginSteps.typePassword(Constants.USER_PASS);
        loginSteps.clickLogin();
        loginSteps.goToAccount();
        loginSteps.logOff();
        loginSteps.loggedOffMessage();

    }

    @Test
    public void loginWithInvalidCredentials(){
        loginSteps.navigateToLoginPage();
        loginSteps.setUserEmail(Constants.USER_NAME);
        loginSteps.typePassword("123456");
        loginSteps.clickLogin();
        loginSteps.checkIncorrectLogin();
    }


    @Test
    public void checkIncorrectLoginMessage(){
        loginSteps.navigateToLoginPage();
        loginSteps.setUserEmail(Constants.USER_NAME);
        loginSteps.clickLogin();
        loginSteps.checkIncorrectLogin();
    }

    @Test
    public void forgottenPasswordRequest(){
        loginSteps.navigateToLoginPage();
        loginSteps.forgotPasswordButton();
        loginSteps.inputLoginName(Constants.USER_NAME);
        loginSteps.inputEmailAddress(Constants.USER_EMAIL);
        loginSteps.pressToSendRequestPasswordChange();
        loginSteps.requestSuccessfullySentForPasswordChange();
    }



}
