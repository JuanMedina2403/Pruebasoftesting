package com.qa.automation.pages;

import com.qa.automation.config.ConfigReader;
import com.qa.automation.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public abstract class BasePage {

    protected final WebDriver driver;
    protected final WaitUtils waitUtils;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver, ConfigReader.getInstance().getExplicitTimeout());
        PageFactory.initElements(driver, this);
    }

    protected void click(WebElement element) {
        waitUtils.waitForClickable(element).click();
    }

    protected void type(WebElement element, String value) {
        WebElement visibleElement = waitUtils.waitForVisibility(element);
        visibleElement.clear();
        visibleElement.sendKeys(value);
    }

    protected void selectByVisibleText(WebElement element, String visibleText) {
        Select dropdown = new Select(waitUtils.waitForVisibility(element));
        dropdown.selectByVisibleText(visibleText);
    }

    protected WebElement waitForVisibility(WebElement element) {
        return waitUtils.waitForVisibility(element);
    }

    protected WebElement waitForVisibility(By locator) {
        return waitUtils.waitForVisibility(locator);
    }

    protected String getText(WebElement element) {
        return waitUtils.waitForVisibility(element).getText();
    }

    protected void setCheckboxState(WebElement element, boolean shouldBeChecked) {
        WebElement checkbox = waitUtils.waitForClickable(element);
        if (checkbox.isSelected() != shouldBeChecked) {
            checkbox.click();
        }
    }

    protected void scrollIntoView(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior:'instant',block:'center'});", element);
    }

    protected void enableElement(WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].removeAttribute('disabled');arguments[0].removeAttribute('readonly');",
                element);
    }
}
