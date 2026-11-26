package org.nttdata.Questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.nttdata.Pages.CartPage;
import org.nttdata.Utils.Parameters;

import java.util.Collection;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public final class CartProductList {

    private CartProductList() {
    }
    //lista del carrito en una lista por si hay mas productos agregados
    public static Question<Collection<String>> titles() {
        return actor -> {
            actor.attemptsTo(
                    WaitUntil.the(CartPage.CART_PRODUCT_TITLES, isVisible())
                            .forNoMoreThan(Parameters.DEFAULT_TIMEOUT_SECONDS).seconds());
            return Text.ofEach(CartPage.CART_PRODUCT_TITLES).answeredBy(actor);
        };
    }
}
