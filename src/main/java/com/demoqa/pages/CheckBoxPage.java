package com.demoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

public class CheckBoxPage extends BasePage {

    private static final String PAGE_URL = "/checkbox";

    public CheckBoxPage(WebDriver driver) {
        super(driver);
    }

    public void navigateTo(String baseUrl) {
        driver.get(baseUrl + PAGE_URL);
        // Wait for the root checkbox list item to appear
        wait.waitForVisible(By.cssSelector("li.rct-node"));
    }

    public void expandAll() {
        // DemoQA expand/collapse buttons are SVG buttons — find by class on the button wrapper
        List<WebElement> buttons = driver.findElements(By.cssSelector("button.rct-option"));
        // First button = expand all, second = collapse all
        if (!buttons.isEmpty()) {
            scrollIntoView(buttons.get(0));
            jsClick(buttons.get(0));
            try { Thread.sleep(600); } catch (InterruptedException ignored) {}
        }
    }

    public void collapseAll() {
        List<WebElement> buttons = driver.findElements(By.cssSelector("button.rct-option"));
        // Second button = collapse all
        if (buttons.size() > 1) {
            scrollIntoView(buttons.get(1));
            jsClick(buttons.get(1));
            try { Thread.sleep(600); } catch (InterruptedException ignored) {}
        }
    }

    public void selectHomeCheckbox() {
        // The Home node is the first li.rct-node — click its label
        WebElement homeLabel = wait.waitForClickable(
                By.cssSelector("li.rct-node:first-child label")
        );
        scrollIntoView(homeLabel);
        jsClick(homeLabel);
    }

    public void selectCheckboxByLabel(String label) {
        expandAll();
        // After expand, find the label whose span text matches
        WebElement labelEl = wait.waitForClickable(
                By.xpath("//label[.//span[contains(@class,'rct-title') and text()='" + label + "']]")
        );
        scrollIntoView(labelEl);
        jsClick(labelEl);
    }

    public boolean isResultDisplayed() {
        try {
            return wait.waitForVisible(By.id("result")).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getResultText() {
        return driver.findElement(By.id("result")).getText();
    }

    public List<String> getSelectedItems() {
        List<WebElement> items = driver.findElements(By.cssSelector("#result .text-success"));
        return items.stream().map(WebElement::getText).collect(Collectors.toList());
    }
}