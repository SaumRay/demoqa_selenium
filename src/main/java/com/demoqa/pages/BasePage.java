package com.demoqa.pages;

import com.demoqa.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;

public abstract class BasePage {

    protected WebDriver driver;
    protected WaitUtils wait;
    protected JavascriptExecutor js;
    protected Actions actions;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
        this.js = (JavascriptExecutor) driver;
        this.actions = new Actions(driver);
        PageFactory.initElements(driver, this);
    }

    protected void click(WebElement element) {
        wait.waitForClickable(element).click();
    }

    protected void click(By locator) {
        wait.waitForClickable(locator).click();
    }

    protected void jsClick(WebElement element) {
        dismissAds();
        js.executeScript("arguments[0].click();", element);
    }

    protected void type(WebElement element, String text) {
        wait.waitForVisible(element).clear();
        element.sendKeys(text);
    }

    protected String getText(WebElement element) {
        return wait.waitForVisible(element).getText();
    }

    protected void scrollIntoView(WebElement element) {
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
    }

    protected boolean isDisplayed(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Removes ad iframes and banners that overlap and block clicks on demoqa.com
    protected void dismissAds() {
        try {
            js.executeScript(
                    "document.querySelectorAll('iframe, #fixedban, .fixed-banner, [id*=\"ad\"], [class*=\"ad-\"]')" +
                            ".forEach(e => e.remove());"
            );
        } catch (Exception ignored) {}
    }

    protected void waitForPageLoad() {
        wait.waitForInvisibility(By.cssSelector(".spinner, .loading"));
    }
}