package org.fasttrackit.pages;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.support.ui.WebDriverWait;


public class HomePage extends BasePage {




    @FindBy(linkText = "Login or register")
    private WebElementFacade accountButton;

    @FindBy(css = "a[class='top menu_account']")
    private WebElementFacade WelcomeMessage;

    @FindBy(xpath = "//a[.//span[text()='Cart']]")
    private WebElementFacade goToCart;

    public void clickOnAccountButton() {
        accountButton.waitUntilClickable().click();
    }

    public boolean isWelcomeMessageDisplayed(){
        return WelcomeMessage.isDisplayed();
    }

    public void clickOnMenuCartButton(){
        clickOn(goToCart);
    }

}
