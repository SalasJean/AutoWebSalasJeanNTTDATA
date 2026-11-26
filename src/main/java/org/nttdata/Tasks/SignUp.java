package org.nttdata.Tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.nttdata.Pages.HomePage;
import org.nttdata.Pages.SignupModal;
import org.nttdata.Utils.AlertState;
import org.nttdata.Utils.CredentialManager;
import org.nttdata.Utils.Parameters;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isNotVisible;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public final class SignUp {

    private SignUp() {
    }
 //metodos para tener un registro limio y atomizado siempre
    public static Performable openModal() {
        return Task.where("{0} abre el modal de Sign up",
                WaitUntil.the(HomePage.BTN_SIGN_UP, isClickable())
                        .forNoMoreThan(Parameters.DEFAULT_TIMEOUT_SECONDS).seconds(),
                Click.on(HomePage.BTN_SIGN_UP),
                WaitUntil.the(SignupModal.SIGNUP_MODAL, isVisible())
                        .forNoMoreThan(Parameters.DEFAULT_TIMEOUT_SECONDS).seconds(),
                WaitUntil.the(SignupModal.INP_SIGNUP_USERNAME, isVisible())
                        .forNoMoreThan(Parameters.DEFAULT_TIMEOUT_SECONDS).seconds());
    }

    public static Performable enterCredentials(String username, String password) {
        return Task.where("{0} ingresa credenciales en Sign up",
                FieldInput.enterOrClear(SignupModal.INP_SIGNUP_USERNAME, username),
                FieldInput.enterOrClear(SignupModal.INP_SIGNUP_PASSWORD, password));
    }

    public static Performable submit() {
        return Task.where("{0} confirma el registro en Sign up",
                AlertState.resetAction(),
                WaitUntil.the(SignupModal.BTN_SIGNUP_SUBMIT, isClickable())
                        .forNoMoreThan(Parameters.DEFAULT_TIMEOUT_SECONDS).seconds(),
                Click.on(SignupModal.BTN_SIGNUP_SUBMIT));
    }

    public static Performable submitGeneratedCredentials() {
        return Task.where("{0} registra credenciales generadas desde configuracion", actor -> {
            CredentialManager.UserCredentials credentials = CredentialManager.generateAndStoreCredentials();
            actor.attemptsTo(
                    enterCredentials(credentials.username(), credentials.password()),
                    submit());
        });
    }

    public static Performable registerGeneratedUser() {
        return Task.where("{0} registra un nuevo usuario generado desde configuracion", actor -> {
            CredentialManager.UserCredentials credentials = CredentialManager.generateAndStoreCredentials();
            actor.attemptsTo(
                    openModal(),
                    enterCredentials(credentials.username(), credentials.password()),
                    submit(),
                    AcceptAlert.now(),
                    WaitUntil.the(SignupModal.SIGNUP_MODAL, isNotVisible())
                            .forNoMoreThan(Parameters.DEFAULT_TIMEOUT_SECONDS).seconds());
        });
    }
}
