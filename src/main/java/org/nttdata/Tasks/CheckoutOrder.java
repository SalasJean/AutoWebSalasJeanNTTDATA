package org.nttdata.Tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.nttdata.Pages.CartPage;
import org.nttdata.Pages.ConfirmationModal;
import org.nttdata.Pages.OrderModal;
import org.nttdata.Utils.AlertState;
import org.nttdata.Utils.Parameters;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isNotVisible;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public final class CheckoutOrder {

    private CheckoutOrder() {
    }

    public static Performable startPlaceOrder() {
        return Task.where("{0} inicia la orden de compra con Place Order",
                WaitUntil.the(CartPage.BTN_PLACE_ORDER, isClickable())
                        .forNoMoreThan(Parameters.DEFAULT_TIMEOUT_SECONDS).seconds(),
                Click.on(CartPage.BTN_PLACE_ORDER),
                WaitUntil.the(OrderModal.ORDER_MODAL, isVisible())
                        .forNoMoreThan(Parameters.DEFAULT_TIMEOUT_SECONDS).seconds(),
                WaitUntil.the(OrderModal.INP_NAME, isVisible())
                        .forNoMoreThan(Parameters.DEFAULT_TIMEOUT_SECONDS).seconds());
    }

    public static Performable fillOrderForm(
            String name, String country, String city, String card, String month, String year) {
        return Task.where("{0} completa el formulario de orden de compra",
                FieldInput.enterOrClear(OrderModal.INP_NAME, name),
                FieldInput.enterOrClear(OrderModal.INP_COUNTRY, country),
                FieldInput.enterOrClear(OrderModal.INP_CITY, city),
                FieldInput.enterOrClear(OrderModal.INP_CARD, card),
                FieldInput.enterOrClear(OrderModal.INP_MONTH, month),
                FieldInput.enterOrClear(OrderModal.INP_YEAR, year));
    }

    public static Performable confirmPurchase() {
        return Task.where("{0} confirma la compra con Purchase",
                AlertState.resetAction(),
                WaitUntil.the(OrderModal.BTN_PURCHASE, isClickable())
                        .forNoMoreThan(Parameters.DEFAULT_TIMEOUT_SECONDS).seconds(),
                Click.on(OrderModal.BTN_PURCHASE));
    }

    public static Performable acceptConfirmationModal() {
        return Task.where("{0} acepta el modal SweetAlert de confirmacion",
                WaitUntil.the(ConfirmationModal.BTN_CONFIRMATION_OK, isClickable())
                        .forNoMoreThan(Parameters.DEFAULT_TIMEOUT_SECONDS).seconds(),
                Click.on(ConfirmationModal.BTN_CONFIRMATION_OK),
                WaitUntil.the(ConfirmationModal.CONFIRMATION_MODAL, isNotVisible())
                        .forNoMoreThan(Parameters.DEFAULT_TIMEOUT_SECONDS).seconds());
    }
}
