package com.Pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ReusableFunctions.SeleniumReusable;

public class SearchPage {

    WebDriver driver;
    SeleniumReusable se;

    public SearchPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        se = new SeleniumReusable(driver);
    }

    // Search input
    @FindBy(name = "q")
    private WebElement searchText;

    // Example: logo or home identifier (update if needed)
    @FindBy(xpath = "//img[@title='Flipkart']")
    private WebElement homePageIdentifier;

    // Example: search results container
    @FindBy(xpath = "//span[contains(text(),'results')]")
    private WebElement searchResultText;

    public void search(String text) {
        se.EnterValue(searchText, text);
    }

    public void clickSearch() {
        searchText.sendKeys(Keys.ENTER);
    }

    public void homeScreen() {
        System.out.println("Home page displayed: " + homePageIdentifier.isDisplayed());
    }

    public void verifyResults() {
        System.out.println("Search result page displayed: " + searchResultText.isDisplayed());
        System.out.println("Page title: " + driver.getTitle());
    }
    
    @FindBy(xpath = "//button[contains(text(),'✕') or contains(text(),'X')]")
    private WebElement closePopupBtn;

    public void closePopup() {
        try {
            closePopupBtn.click();
            System.out.println("Popup closed");
        } catch (Exception e) {
            System.out.println("Popup not displayed");
        }
    }

}
