package org.fasttrackit.steps;

import com.fasterxml.jackson.databind.ser.Serializers;
import net.serenitybdd.annotations.Step;
import org.fasttrackit.utils.Messages;
import org.junit.Assert;

public class SearchSteps extends BaseSteps {

    @Step
    public void searchItemOnSearchBar(String item){
        searchPage.setSearchItem(item);
    }

    @Step
    public void clickSearchButton(){
        searchPage.clickSearchButton();
    }

    @Step
    public void getItemName(){
        Assert.assertEquals(Messages.ITEM,searchPage.searchedItem());
    }





}
