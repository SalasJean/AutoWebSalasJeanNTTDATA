package org.nttdata.Tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.nttdata.Pages.HomePage;
import org.nttdata.Utils.Parameters;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public final class NavigateHome {

    private NavigateHome() {
    }

    public static Performable theHomePage() {
        return Task.where("{0} abre la pagina principal de Demoblaze",
                Open.browserOn().the(HomePage.class),
                WaitUntil.the(HomePage.CATALOG_CONTAINER, isVisible())
                        .forNoMoreThan(Parameters.DEFAULT_TIMEOUT_SECONDS).seconds());
    }

    public static Performable viaNavbar() {
        return Task.where("{0} navega al inicio desde la barra de navegacion",
                WaitUntil.the(HomePage.LNK_HOME, isClickable())
                        .forNoMoreThan(Parameters.DEFAULT_TIMEOUT_SECONDS).seconds(),
                Click.on(HomePage.LNK_HOME),
                WaitUntil.the(HomePage.CATALOG_CONTAINER, isVisible())
                        .forNoMoreThan(Parameters.DEFAULT_TIMEOUT_SECONDS).seconds());
    }
}
