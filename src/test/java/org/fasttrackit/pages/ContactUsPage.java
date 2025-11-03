package org.fasttrackit.pages;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.WebElementFacade;

public class ContactUsPage extends BasePage{

    @FindBy(linkText = "Contact Us")
    private WebElementFacade contactUsPage;

    @FindBy(id="ContactUsFrm_first_name")
    private WebElementFacade contactFormFirstNameInput;

    @FindBy(id = "ContactUsFrm_email")
    private WebElementFacade contactFormEmailInput;

    @FindBy(id="ContactUsFrm_enquiry")
    private WebElementFacade contactUsFormMessage;

    @FindBy(css = "button[title='Submit']")
    private WebElementFacade clickSubmit;

    @FindBy(xpath = "//section[@class='mb40']/p[contains(text(),'successfully sent')]")
    private WebElementFacade messageSent;

    @FindBy(css = "div.element_error.has-error")
    private WebElementFacade errorEmailNotValid;

    public void goToContactUsPage(){
        clickOn(contactUsPage);
    }

    public void formFirstNameInput(String name){
        typeInto(contactFormFirstNameInput, name);
    }

    public void formEmailInput(String email){
        typeInto(contactFormEmailInput,email);
    }

    public void contactUsFormMessageText(String text){
        typeInto(contactUsFormMessage,text);
    }

    public void clickSubmitButton(){
        clickOn(clickSubmit);
    }

    public String enquirySuccessfullySent(){
        waitFor(messageSent);
        return messageSent.getText();
    }

    public String alertUnvalidEmail(){
        waitFor(errorEmailNotValid);
        return errorEmailNotValid.getText().replaceAll("\\s+", " ").trim();
    }


}
