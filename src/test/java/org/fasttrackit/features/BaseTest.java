package org.fasttrackit.features;


import net.serenitybdd.annotations.Managed;
import net.serenitybdd.annotations.Steps;
import net.serenitybdd.junit.runners.SerenityRunner;
import org.fasttrackit.pages.WishlistPage;
import org.fasttrackit.steps.*;
import org.fasttrackit.utils.Constants;
import org.junit.After;
import org.junit.Before;
import org.junit.runner.RunWith;
import org.openqa.selenium.WebDriver;

@RunWith(SerenityRunner.class)
public class BaseTest {


    @Managed(uniqueSession = true)
    public WebDriver driver;

    @Steps
    protected LoginSteps loginSteps;
    @Steps
    protected AddToCartSteps addToCartSteps;
    @Steps
    protected CheckoutSteps checkoutSteps;
    @Steps
    protected RegisterPageSteps registerPageSteps;
    @Steps
    protected SearchSteps searchSteps;
    @Steps
    protected BaseSteps baseSteps;
    @Steps
    protected ContactUsSteps contactUsSteps;
    @Steps
    protected WishlistSteps wishlistSteps;


    @Before
    public void initializeTests(){
        driver.manage().window().maximize();
        driver.get(Constants.BASE_URL);
    }

    @After
    public void quitPage(){
        driver.quit();
    }


}
