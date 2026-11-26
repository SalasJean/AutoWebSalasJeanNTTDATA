package org.nttdata.Pages;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public final class ConfirmationModal {

    public static final Target CONFIRMATION_MODAL = Target.the("Modal SweetAlert de confirmacion de compra")
            .located(By.cssSelector("div.sweet-alert.visible"));

    public static final Target LBL_CONFIRMATION_TITLE = Target.the("Titulo de confirmacion SweetAlert")
            .located(By.cssSelector("div.sweet-alert h2"));

    public static final Target LBL_CONFIRMATION_DETAILS = Target.the("Detalle de confirmacion SweetAlert")
            .located(By.cssSelector("div.sweet-alert p.lead"));

    public static final Target BTN_CONFIRMATION_OK = Target.the("Boton OK de confirmacion SweetAlert")
            .located(By.cssSelector("div.sweet-alert button.confirm"));

    private ConfirmationModal() {
    }
}
