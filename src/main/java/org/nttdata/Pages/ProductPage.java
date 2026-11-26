package org.nttdata.Pages;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public final class ProductPage {
//las salidas en string aqui son el resultado esperado testeado mediante las pruevas de humo mediante testing manual
    public static final Target LBL_PRODUCT_TITLE = Target.the("Titulo del producto")
            .located(By.cssSelector("#tbodyid h2.name"));

    public static final Target BTN_ADD_TO_CART = Target.the("Boton Add to cart")
            .located(By.cssSelector("#tbodyid a.btn-success"));

    private ProductPage() {
    }
}
