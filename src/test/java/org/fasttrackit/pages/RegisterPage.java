package org.fasttrackit.pages;


import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.WebElementFacade;

public class RegisterPage extends BasePage{

    @FindBy(id = "customernav")
    private WebElementFacade registerAccountMenu;

    @FindBy(css = "button[class='btn btn-orange pull-right'")
    private WebElementFacade clickContinueButton;

    @FindBy(id = "AccountFrm_firstname")
    private WebElementFacade inputFirstName;

    @FindBy(id = "AccountFrm_lastname")
    private WebElementFacade inputLastName;

    @FindBy(id = "AccountFrm_email")
    private WebElementFacade inputEmailAddress;

    @FindBy(id = "AccountFrm_address_1")
    private WebElementFacade inputAddress;

    @FindBy(id = "AccountFrm_city")
    private WebElementFacade inputCity;

    @FindBy(id = "AccountFrm_country_id")
    private WebElementFacade selectCountry;

    @FindBy(id = "AccountFrm_zone_id")
    private WebElementFacade selectRegion;

    @FindBy(id = "AccountFrm_postcode")
    private WebElementFacade inputPostcode;

    @FindBy(id = "AccountFrm_loginname")
    private WebElementFacade inputLoginName;

    @FindBy(id = "AccountFrm_password")
    private WebElementFacade inputPassword;

    @FindBy(id ="AccountFrm_confirm")
    private WebElementFacade confirmPassword;

    @FindBy(id = "AccountFrm_newsletter0")
    private WebElementFacade newsLetterSubscription;

    @FindBy(id = "AccountFrm_agree")
    private WebElementFacade confirmPolicy;

    @FindBy(css = "button[title='Continue']")
    private WebElementFacade pressContinueButton;

    @FindBy(css = "div.text-danger")
    private WebElementFacade errorMessage;

    public void registerAccountMenu(){
        clickOn(registerAccountMenu);
    }

    public void clickContinueButton(){
        clickOn(clickContinueButton);
    }

    public void inputFirstName(String name){
        typeInto(inputFirstName,name);
    }

    public void inputLasttName(String name){
        typeInto(inputLastName,name);
    }

    public void inputEmail(String email){
        typeInto(inputEmailAddress,email);
    }

    public void inputAddress(String address){
        typeInto(inputAddress,address);
    }

    public void inputCity(String city){
        typeInto(inputCity,city);
    }

    public void selectCountry(String countryDropdown){
        selectCountry.waitUntilVisible();
        selectCountry.selectByVisibleText(countryDropdown);
    }

    public void selectRegion(String regionDropdown){
        selectRegion.waitUntilVisible();
        selectRegion.selectByVisibleText(regionDropdown);
    }

    public void inputZipCode(String code){
        typeInto(inputPostcode,code);
    }

    public void inputLoginName(String name){
        typeInto(inputLoginName,name);
    }

    public void inputPassword(String password){
        typeInto(inputPassword,password);
    }

    public void inputConfirmPassword(String confirm){
        typeInto(confirmPassword,confirm);
    }

    public void newsLetterSubscription(){
        clickOn(newsLetterSubscription);
    }

    public void checkPolicy(){
        clickOn(confirmPolicy);
    }

    public void pressContinueButton(){
        clickOn(pressContinueButton);
    }


}
