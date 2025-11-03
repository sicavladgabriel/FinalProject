package org.fasttrackit.pages;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;

public class AccountPage extends BasePage {

    @FindBy(id = "customer_menu_top")
    private WebElementFacade welcomeTextElement;



    public boolean isWelcomeText(){
       return welcomeTextElement.containsOnlyText("Welcome back Joffrey");
    }



}
