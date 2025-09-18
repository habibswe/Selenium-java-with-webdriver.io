package StepDefination;

import Locator.Myassistant;  
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import utilis.HTML_TO_PDF;
import utilis.TestContextSetup;

public class My_Assistant {
    private TestContextSetup testContextSetup;
    private WebDriver driver;
    private Myassistant myassistant; 
    private HTML_TO_PDF html_to_pdf;
    private int wait = 3000;

    public My_Assistant(TestContextSetup testContextSetup) {
        this.testContextSetup = testContextSetup;
        this.driver = testContextSetup.driver;
        this.myassistant = testContextSetup.pageObjectManager.getMyassistant(); // ✅ consistent
    }


    @Then("Input the Email address")
    public void inputTheEmailaddress() {
        testContextSetup.testBase.waitForVisibility(
            myassistant.Email(), 10).sendKeys("habib.qtec@gmail.com");
    }

    @And("Input The Password")
    public void inputThePassword() {
        testContextSetup.testBase.waitForVisibility(
            myassistant.Password_(), 10).sendKeys("asdfgh");
    }

    @When("Click SIGN IN")
    public void clickSIGNIN() {
        testContextSetup.testBase.waitForClickability(myassistant.SingnIN_(), 10).click();
    }

    
 @When("Check that amal logo is displayed")
public void checkThatAmalLogoIsDisplayed() {
    boolean logoVisible = testContextSetup.testBase.waitForClickability(myassistant.logo(), 10).isDisplayed();
    System.out.println("Amal logo displayed: " + logoVisible);
}

    

}
