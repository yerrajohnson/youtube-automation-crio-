
package demo.wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Wrappers {

    WebDriver driver;
    WebDriverWait wait;

    public Wrappers(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

   public void click(By locator) {
    WebElement element = wait.until(driver -> {
        List<WebElement> elements = driver.findElements(locator);

        for (WebElement item : elements) {
            if (item.isDisplayed() && item.isEnabled()) {
                return item;
            }
        }
        return null;
    });

    ((JavascriptExecutor) driver).executeScript(
        "arguments[0].scrollIntoView({block: 'center'});", element
    );

    wait.until(driver -> element.isDisplayed() && element.isEnabled());
    element.click();
}

    // Type text into an input element
    public void type(By locator, String text) {

        WebElement element = wait.until(
            ExpectedConditions.visibilityOfElementLocated(locator)
        );

        element.clear();
        element.sendKeys(text);
    }

    // Retrieve text from an element
    public String getText(By locator) {

        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(locator)
        ).getText();
    }

    // Scroll down to the bottom of the page
    public void scrollPageDown() {

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
            "window.scrollTo(0, document.documentElement.scrollHeight);"
        );
    }

    // Scroll an element into the visible area
    public void scrollToElement(By locator) {

        WebElement element = wait.until(
            ExpectedConditions.presenceOfElementLocated(locator)
        );

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
            "arguments[0].scrollIntoView(true);", element
        );
    }

    // Scroll a horizontal carousel to its rightmost position
    public void scrollToRight(By locator) {

        WebElement element = wait.until(
            ExpectedConditions.presenceOfElementLocated(locator)
        );

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
            "arguments[0].scrollLeft = arguments[0].scrollWidth;",
            element
        );
    }

    // Click Next until the carousel reaches its final position
    public void clickNextUntilEnd(
        By buttonLocator,
        By movieLocator
    ) {

        while (true) {

            List<WebElement> buttons =
                driver.findElements(buttonLocator);

            if (buttons.isEmpty() || !buttons.get(0).isDisplayed()) {
                break;
            }

            WebElement button = buttons.get(0);

            if ("true".equals(button.getAttribute("aria-disabled"))) {
                break;
            }

            click(buttonLocator);

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
