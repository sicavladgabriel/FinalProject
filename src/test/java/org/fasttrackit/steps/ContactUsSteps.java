package org.fasttrackit.steps;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.annotations.Steps;
import org.fasttrackit.utils.Messages;
import org.junit.Assert;

public class ContactUsSteps extends BaseSteps{

    @Step
    public void navigateToContactUsPage(){
        contactUsPage.goToContactUsPage();
    }

    @Step
    public void inputContactUsFormFirstName(String name){
        contactUsPage.formFirstNameInput(name);
    }

    @Step
    public void inputContactUsFormEmail(String email){
        contactUsPage.formEmailInput(email);
    }

    @Step
    public void inputContactUsMessage(String message){
        contactUsPage.contactUsFormMessageText(message);
    }

    @Step
    public void submitContactUsForm(){
        contactUsPage.clickSubmitButton();
    }

    @Step
    public void checkSentMessage(){
        Assert.assertEquals(Messages.MESSAGE_SENT,contactUsPage.enquirySuccessfullySent());
    }


    @Step
    public void errorEmailNotValid(){
        Assert.assertEquals(Messages.UNVALID_EMAIL_ERROR.trim(), contactUsPage.alertUnvalidEmail());
    }



}
