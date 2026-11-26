package org.nttdata.Pages;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public final class SignupModal {
    //de la misma forma aqui, ademso de usarse xpath del navegador para saber con prescicion cada componente
    public static final Target SIGNUP_MODAL = Target.the("Modal de registro Sign up")
            .located(By.id("signInModal"));

    public static final Target INP_SIGNUP_USERNAME = Target.the("Campo usuario en Sign up")
            .located(By.id("sign-username"));

    public static final Target INP_SIGNUP_PASSWORD = Target.the("Campo contrasena en Sign up")
            .located(By.id("sign-password"));

    public static final Target BTN_SIGNUP_SUBMIT = Target.the("Boton confirmar registro en Sign up")
            .located(By.cssSelector("#signInModal button.btn-primary"));

    private SignupModal() {
    }
}
