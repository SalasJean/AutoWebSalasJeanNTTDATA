package org.nttdata.Tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.nttdata.Utils.AlertState;
import org.nttdata.Utils.Parameters;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public final class AcceptAlert {

    private AcceptAlert() {
    }
    //aqui se estan definiendo las tareas que este atutomatizado esta haciendo, obiamente haceindo uso del accionador(actor) el cual es el que interactua con el navegador
    //como tal es que manipulara el navegador al ser el componente central del del patron de disenio osea screeplay
    public static Performable now() {
        return Task.where("{0} acepta la alerta del navegador", actor -> {
            if (AlertState.wasConsumed()) {
                AlertState.reset();
                return;
            }
            WebDriverWait wait = new WebDriverWait(
                    BrowseTheWeb.as(actor).getDriver(),
                    Duration.ofSeconds(Parameters.DEFAULT_TIMEOUT_SECONDS));
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            alert.accept();
        });
    }
}
