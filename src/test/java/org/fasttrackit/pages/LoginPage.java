package org.fasttrackit.pages;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

import static org.fasttrackit.utils.Messages.SUCCESFULLY_LOGGEDOFF_TEXT;

public class LoginPage extends BasePage {

    @FindBy(id = "loginFrm_loginname")
    private WebElementFacade usernameField;

    @FindBy(id = "loginFrm_password")
    private WebElementFacade passwordfield;

    @FindBy(css = "button[title='Login']")
    private WebElementFacade loginButton;

    @FindBy(css = "a.top.menu_account")
    private WebElementFacade clickOnAccount;

    @FindBy(linkText = "Logoff")
    private WebElementFacade logOffButton;

    @FindBy(css = "div.alert-error")
    private WebElementFacade incorrectLoginText;

    @FindBy(css = "section.mb40 p:not(:empty)")
    private List<WebElement> loggedOffAccount;

    @FindBy(linkText = "Forgot your password?")
    private WebElementFacade forgotPassword;

    @FindBy(id = "forgottenFrm_loginname")
    private WebElementFacade forgottenLoginNameInput;

    @FindBy(id = "forgottenFrm_email")
    private WebElementFacade forgottenLoginEmailInput;

    @FindBy(css = "button[type='submit']")
    private WebElementFacade sendRequestPasswordChange;

    @FindBy(css = "div.alert-success")
    private WebElementFacade linkSuccessfullySent;


    public void setUsernameField(String value) {
        typeInto(usernameField,value);
    }
    public void setPasswordfield(String value) {
        typeInto(passwordfield, value);
    }
        public void clickLoginButton(){
        clickOn(loginButton);
    }

    public void clickOnlogOffButton(){
        clickOn(logOffButton);
    }

    public void clickOnAccount(){
        clickOn(clickOnAccount);
    }

    public String getErrorIncorrectLoginText(){
        waitFor(incorrectLoginText);
        return incorrectLoginText.getText().replace("×", "").trim();
    }

    public String succesfullyLoggedOutMessage(){
        StringBuilder fullMessage = new StringBuilder();
        for (WebElement p :loggedOffAccount ) {
            String text = p.getText().trim();
            if (!text.isEmpty()) {
                fullMessage.append(text);
            }
        }
        return fullMessage.toString().trim();
    }

    public void clickforgotPassword(){
        clickOn(forgotPassword);
    }

    public void inputLoginName(String name){
        typeInto(forgottenLoginNameInput,name);
    }

    public void inputEmailAddress(String email){
        typeInto(forgottenLoginEmailInput,email);
    }

    public void sendRequest(){
        clickOn(sendRequestPasswordChange);
    }

    public String passwordRequestSent(){
        waitFor(linkSuccessfullySent);
        return linkSuccessfullySent.getText().replace("×", "").trim();
    }

}
