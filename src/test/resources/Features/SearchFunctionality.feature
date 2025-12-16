Feature: Search functionality on Flipkart

  @Test
  Scenario: To validate the search functionality
    Given I launch the Flipkart application
    When I close the popup
    Then I should be in the Home page
    Given the user enters the text in the search field
    When the user clicks the search button
    Then the user should navigate to the search result page and display the relevent details