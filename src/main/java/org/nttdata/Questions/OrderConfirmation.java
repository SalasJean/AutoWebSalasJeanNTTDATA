package org.nttdata.Questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.nttdata.Pages.ConfirmationModal;
import org.nttdata.Utils.Parameters;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public final class OrderConfirmation {

    private OrderConfirmation() {
    }
//aqui nos mostrara el modal de confirmacion cuando la compra se haga efecto
    public static Question<String> title() {
        return actor -> {
            actor.attemptsTo(
                    WaitUntil.the(ConfirmationModal.CONFIRMATION_MODAL, isVisible())
                            .forNoMoreThan(Parameters.DEFAULT_TIMEOUT_SECONDS).seconds(),
                    WaitUntil.the(ConfirmationModal.LBL_CONFIRMATION_TITLE, isVisible())
                            .forNoMoreThan(Parameters.DEFAULT_TIMEOUT_SECONDS).seconds());
            return Text.of(ConfirmationModal.LBL_CONFIRMATION_TITLE).answeredBy(actor).trim();
        };
    }

    public static Question<String> details() {
        return actor -> {
            actor.attemptsTo(
                    WaitUntil.the(ConfirmationModal.CONFIRMATION_MODAL, isVisible())
                            .forNoMoreThan(Parameters.DEFAULT_TIMEOUT_SECONDS).seconds(),
                    WaitUntil.the(ConfirmationModal.LBL_CONFIRMATION_DETAILS, isVisible())
                            .forNoMoreThan(Parameters.DEFAULT_TIMEOUT_SECONDS).seconds());
            return Text.of(ConfirmationModal.LBL_CONFIRMATION_DETAILS).answeredBy(actor);
        };
    }
}
