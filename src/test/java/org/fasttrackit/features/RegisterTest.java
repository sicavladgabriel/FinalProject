package org.fasttrackit.features;

import org.fasttrackit.utils.Constants;
import org.junit.Test;

public class RegisterTest extends BaseTest{


    @Test
    public void registerNewAccount(){
        registerPageSteps.clickOnRegisterAccountMenu();
        registerPageSteps.continueToRegisterAccount();
        registerPageSteps.inputFirstName(Constants.FIRST_NAME);
        registerPageSteps.inputLastName(Constants.LAST_NAME);
        registerPageSteps.inputEmail(Constants.EMAIL_ADDRESS);
        registerPageSteps.inputAddress(Constants.ADDRESS);
        registerPageSteps.inputCity(Constants.CITY);
        registerPageSteps.selectCountry("Romania");
        registerPageSteps.selectRegion("Cluj");
        registerPageSteps.inputZipCode(Constants.ZIP_CODE);
        registerPageSteps.inputLoginName(Constants.LOGIN_NAME);
        registerPageSteps.inputPassword(Constants.PASSWORD);
        registerPageSteps.inputConfirmPassword(Constants.CONFIRM_PASSWORD);
        registerPageSteps.newsletterSubscription();
        registerPageSteps.agreeToPolicy();
        registerPageSteps.clickContinueButton();

    }

    @Test
    public void registerAccountWithExistingEmail() {
        registerPageSteps.clickOnRegisterAccountMenu();
        registerPageSteps.continueToRegisterAccount();
        registerPageSteps.inputFirstName(Constants.FIRST_NAME);
        registerPageSteps.inputLastName(Constants.LAST_NAME);
        registerPageSteps.inputEmail("joffbar@gimail.com");
        registerPageSteps.inputAddress(Constants.ADDRESS);
        registerPageSteps.inputCity(Constants.CITY);
        registerPageSteps.selectCountry("Romania");
        registerPageSteps.selectRegion("Cluj");
        registerPageSteps.inputZipCode(Constants.ZIP_CODE);
        registerPageSteps.inputLoginName(Constants.LOGIN_NAME);
        registerPageSteps.inputPassword(Constants.PASSWORD);
        registerPageSteps.inputConfirmPassword(Constants.CONFIRM_PASSWORD);
        registerPageSteps.newsletterSubscription();
        registerPageSteps.agreeToPolicy();
        registerPageSteps.clickContinueButton();

    }






}
