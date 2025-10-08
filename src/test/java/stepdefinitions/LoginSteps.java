package stepdefinitions;

import io.cucumber.java.en.*;

public class LoginSteps {

    @Given("user is on login page")
    public void user_is_on_login_page() {
        System.out.println("!!!!!  User is on login page !!!!!!");
    }

    @When("user enters valid credentials")
    public void user_enters_valid_credentials() {
        System.out.println(" ** User entered valid credentials **");
    }

    @Then("user should see the dashboard")
    public void user_should_see_the_dashboard() {
        System.out.println("*** User sees the dashboard **");
    }

    @Given("user clicks on logout")
    public void user_clicks_on_logout() {
        System.out.println("*** User has clicked on Log-Out button.. Please wait #### ***");
    }
    @Given("user hits enter")
    public void user_hits_enter() {
        System.out.println("*** User has hit ENTER Key ***");
    }
    @Then("user is logged out")
    public void user_is_logged_out() {
        System.out.println("*** User logged out !! Thanks ***");
    }

    @Given("User is already authenticated")
    public void background() {
        System.out.println("*** User is authenticated.. This is STEP-1 ***");
    }

}
