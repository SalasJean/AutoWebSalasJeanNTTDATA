package org.nttdata.Questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.nttdata.Utils.AlertState;
import org.nttdata.Utils.Parameters;
import org.nttdata.Utils.PreAndProsCondition;
import org.nttdata.Utils.ScreenShot;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public final class ResponseCode {

    private ResponseCode() {
    }
//se le agrego un timer mediante una clase interna de la libreria de selenium de java ese objeto como tal se llama webdriverwait no se usa metosdos porque asi evitamos reinventar la rueda
//recuerda que esta clase del framewoerk de seleniun llamada webdirver wait nos sirve como espera explicita estimado ingeniero

    public static Question<String> alertMessage() {
        return actor -> {
            WebDriverWait wait = new WebDriverWait(
                    BrowseTheWeb.as(actor).getDriver(),
                    Duration.ofSeconds(Parameters.DEFAULT_TIMEOUT_SECONDS));
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            String text = alert.getText();
            ScreenShot.captureAlertScreenshot(PreAndProsCondition.getCurrentEvidenceFolder(), "alerta_" + text);
            alert.accept();
            AlertState.markConsumed();
            return text;
        };
    }
}
