package org.fasttrackit.pages;

import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.WebElementFacade;

import java.util.List;

public class SearchPage extends BasePage{

    @FindBy(id = "filter_keyword")
    private WebElementFacade searchItem;

    @FindBy(css = "div.button-in-search[title='Go']")
    private WebElementFacade clickSearchButton;

    @FindBy(css = "span[class='bgnone']")
    private WebElementFacade itemName;

    @FindBy(xpath = "//td[@class='align_left']/a")
    private List<WebElementFacade> items;

    public void setSearchItem(String item){
        typeInto(searchItem,item);
    }

    public void clickSearchButton() {
        waitFor(clickSearchButton).waitUntilVisible();
        evaluateJavascript("arguments[0].click();", clickSearchButton);
    }



        public String searchedItem(){
        waitFor(itemName);
        return itemName.getText();
    }





}
