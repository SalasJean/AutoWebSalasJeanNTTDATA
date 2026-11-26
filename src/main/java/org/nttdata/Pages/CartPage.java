package org.nttdata.Pages;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public final class CartPage {

    public static final Target CART_PRODUCT_TITLES = Target.the("Titulos de productos en el carrito")
            .located(By.cssSelector("#tbodyid tr.success td:nth-child(2)"));

    public static final Target BTN_PLACE_ORDER = Target.the("Boton Place Order")
            .located(By.cssSelector("button[data-target='#orderModal']"));

    private CartPage() {
    }
}
