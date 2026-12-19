
package demo.wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Wrappers {

    WebDriver driver;
    WebDriverWait wait;

    public Wrappers(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

   public void click(By locator) {

    WebElement element = wait.until(
        ExpectedConditions.presenceOfElementLocated(locator)
    );

    ((JavascriptExecutor) driver).executeScript(
        "arguments[0].click();", element
    );
}

public void scrollPageDown() {
    JavascriptExecutor js = (JavascriptExecutor) driver;
    js.executeScript("window.scrollTo(0, document.documentElement.scrollHeight);");
}

    public String getText(By locator) {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(locator)
        ).getText();
    }

    public void scrollToElement(By locator) {
        WebElement element = wait.until(
            ExpectedConditions.presenceOfElementLocated(locator)
        );

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", element);
    }

    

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

   
public void clickNextUntilEnd(By buttonLocator, By movieLocator) {

    while (true) {

        java.util.List<WebElement> buttons =
            driver.findElements(buttonLocator);

        if (buttons.isEmpty() || !buttons.get(0).isDisplayed()) {
            break;
        }

        WebElement button = buttons.get(0);

        if ("true".equals(button.getAttribute("aria-disabled"))) {
            break;
        }

        // Click the Next arrow using the wrapper method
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