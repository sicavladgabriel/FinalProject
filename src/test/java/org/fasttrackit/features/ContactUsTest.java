package org.fasttrackit.features;

import org.fasttrackit.utils.Constants;
import org.junit.Test;

public class ContactUsTest extends BaseTest{



    @Test
    public void sendEnquiryMessage(){
        contactUsSteps.navigateToContactUsPage();
        contactUsSteps.inputContactUsFormFirstName(Constants.USER_NAME);
        contactUsSteps.inputContactUsFormEmail(Constants.USER_EMAIL);
        contactUsSteps.inputContactUsMessage(Constants.ENQUIRY_MESSAGE);
        contactUsSteps.submitContactUsForm();
        contactUsSteps.checkSentMessage();
    }


    @Test
    public void sendEnquiryMessageWithoutValidEmail(){
        contactUsSteps.navigateToContactUsPage();
        contactUsSteps.inputContactUsFormFirstName(Constants.FIRST_NAME);
        contactUsSteps.inputContactUsFormEmail("johnsnow");
        contactUsSteps.inputContactUsMessage(Constants.ENQUIRY_MESSAGE);
        contactUsSteps.submitContactUsForm();
        contactUsSteps.errorEmailNotValid();
    }

    @Test
    public void sendEnquiryMessageWithRandomCredentials(){
        contactUsSteps.navigateToContactUsPage();
        contactUsSteps.inputContactUsFormFirstName("Juan");
        contactUsSteps.inputContactUsFormEmail("juanjuan@gimail.com");
        contactUsSteps.inputContactUsMessage(Constants.ENQUIRY_MESSAGE);
        contactUsSteps.submitContactUsForm();
        contactUsSteps.checkSentMessage();
    }



}
