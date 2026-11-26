package org.nttdata.Tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.nttdata.Pages.HomePage;
import org.nttdata.Utils.Parameters;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public final class Catalog {

    private Catalog() {
    }

    public static Performable selectCategory(String category) {
        return Task.where("{0} selecciona la categoria " + category,
                WaitUntil.the(HomePage.CATEGORY_OPTION.of(category), isClickable())
                        .forNoMoreThan(Parameters.DEFAULT_TIMEOUT_SECONDS).seconds(),
                Click.on(HomePage.CATEGORY_OPTION.of(category)),
                WaitUntil.the(HomePage.CATALOG_CONTAINER, isVisible())
                        .forNoMoreThan(Parameters.DEFAULT_TIMEOUT_SECONDS).seconds());
    }

    public static Performable selectProduct(String product) {
        return Task.where("{0} selecciona el producto " + product, actor -> {
            Target productTarget = HomePage.PRODUCT_CARD.of(product);
            By locator = By.xpath(productTarget.getCssOrXPathSelector());
            WebDriverWait wait = new WebDriverWait(
                    BrowseTheWeb.as(actor).getDriver(),
                    Duration.ofSeconds(Parameters.DEFAULT_TIMEOUT_SECONDS));
            wait.ignoring(StaleElementReferenceException.class)
                    .until(driver -> {
                        ExpectedConditions.elementToBeClickable(locator).apply(driver).click();
                        return true;
                    });
        });
    }
}
