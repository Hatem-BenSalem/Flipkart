package com.Stepdefinitions;

import java.io.IOException;

import com.Baseclass.Library;
import com.Pages.SearchPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SearchMobile_Testcase extends Library {

    SearchPage sp;

    @Given("I launch the Flipkart application")
    public void i_launch_the_flipkart_application() throws IOException {
        launchapplication();
        sp = new SearchPage(driver); // ✅ always initialize here
    }

    @When("I close the popup")
    public void i_close_the_popup() {
        ensurePageObject();
        sp.closePopup();
    }

    @Then("I should be in the Home page")
    public void i_should_be_in_the_home_page() {
        ensurePageObject();
        sp.homeScreen();
    }

    @Given("the user enters the text in the search field")
    public void the_user_enters_the_text_in_the_search_field() {
        ensurePageObject();
        sp.search("Mobile");
    }

    @When("the user clicks the search button")
    public void the_user_clicks_the_search_button() {
        ensurePageObject();
        sp.clickSearch();
    }

    @Then("the user should navigate to the search result page and display the relevent details")
    public void the_user_should_navigate_to_the_search_result_page_and_display_the_relevent_details() {
        ensurePageObject();
        sp.verifyResults();
    }

    /** Ensures SearchPage is initialized before use */
    private void ensurePageObject() {
        if (sp == null) {
            sp = new SearchPage(driver);
        }
    }
}
