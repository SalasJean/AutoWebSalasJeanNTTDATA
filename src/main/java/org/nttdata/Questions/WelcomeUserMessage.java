package org.nttdata.Questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.nttdata.Pages.HomePage;
import org.nttdata.Utils.Parameters;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public final class WelcomeUserMessage {

    private WelcomeUserMessage() {
    }

    public static Question<String> text() {
        //como se ve en evidencias aqui se captura las respuestas de los modales ya sea en hapoy path o en unhappy path se captura los mensjaes de los alerts
        return actor -> {
            actor.attemptsTo(
                    WaitUntil.the(HomePage.LBL_WELCOME_USER, isVisible())
                            .forNoMoreThan(Parameters.DEFAULT_TIMEOUT_SECONDS).seconds());
            return Text.of(HomePage.LBL_WELCOME_USER).answeredBy(actor).trim();
        };
    }
}
