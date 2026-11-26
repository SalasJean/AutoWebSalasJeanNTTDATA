package org.nttdata.Tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.nttdata.Pages.CartPage;
import org.nttdata.Pages.HomePage;
import org.nttdata.Pages.ProductPage;
import org.nttdata.Utils.AlertState;
import org.nttdata.Utils.Parameters;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public final class ShoppingCart {

    private ShoppingCart() {
    }

    public static Performable addSelectedProduct() {
        return Task.where("{0} agrega el producto seleccionado al carrito",
                AlertState.resetAction(),
                WaitUntil.the(ProductPage.LBL_PRODUCT_TITLE, isVisible())
                        .forNoMoreThan(Parameters.DEFAULT_TIMEOUT_SECONDS).seconds(),
                WaitUntil.the(ProductPage.BTN_ADD_TO_CART, isClickable())
                        .forNoMoreThan(Parameters.DEFAULT_TIMEOUT_SECONDS).seconds(),
                Click.on(ProductPage.BTN_ADD_TO_CART));
    }

    public static Performable open() {
        return Task.where("{0} accede al carrito de compras",
                WaitUntil.the(HomePage.BTN_CART, isClickable())
                        .forNoMoreThan(Parameters.DEFAULT_TIMEOUT_SECONDS).seconds(),
                Click.on(HomePage.BTN_CART),
                WaitUntil.the(CartPage.BTN_PLACE_ORDER, isClickable())
                        .forNoMoreThan(Parameters.DEFAULT_TIMEOUT_SECONDS).seconds());
    }
}
