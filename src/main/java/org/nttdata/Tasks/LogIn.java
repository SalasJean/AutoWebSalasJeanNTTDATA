package org.nttdata.Tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.nttdata.Pages.HomePage;
import org.nttdata.Pages.LoginModal;
import org.nttdata.Utils.AlertState;
import org.nttdata.Utils.CredentialManager;
import org.nttdata.Utils.Parameters;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isNotVisible;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public final class LogIn {
 //metodos para el funcionamiento del login
    private LogIn() {
    }

    public static Performable openModal() {
        return Task.where("{0} abre el modal de Log in",
                WaitUntil.the(HomePage.BTN_LOGIN, isClickable())
                        .forNoMoreThan(Parameters.DEFAULT_TIMEOUT_SECONDS).seconds(),
                Click.on(HomePage.BTN_LOGIN),
                WaitUntil.the(LoginModal.LOGIN_MODAL, isVisible())
                        .forNoMoreThan(Parameters.DEFAULT_TIMEOUT_SECONDS).seconds(),
                WaitUntil.the(LoginModal.INP_LOGIN_USERNAME, isVisible())
                        .forNoMoreThan(Parameters.DEFAULT_TIMEOUT_SECONDS).seconds());
    }

    public static Performable enterCredentials(String username, String password) {
        return Task.where("{0} ingresa credenciales en Log in",
                FieldInput.enterOrClear(LoginModal.INP_LOGIN_USERNAME, username),
                FieldInput.enterOrClear(LoginModal.INP_LOGIN_PASSWORD, password));
    }

    public static Performable submit() {
        return Task.where("{0} confirma el inicio de sesion en Log in",
                AlertState.resetAction(),
                WaitUntil.the(LoginModal.BTN_LOGIN_SUBMIT, isClickable())
                        .forNoMoreThan(Parameters.DEFAULT_TIMEOUT_SECONDS).seconds(),
                Click.on(LoginModal.BTN_LOGIN_SUBMIT));
    }

    public static Performable submitAndWaitForWelcome() {
        return Task.where("{0} confirma el inicio de sesion y espera el saludo",
                submit(),
                WaitUntil.the(LoginModal.LOGIN_MODAL, isNotVisible())
                        .forNoMoreThan(Parameters.DEFAULT_TIMEOUT_SECONDS).seconds(),
                WaitUntil.the(HomePage.LBL_WELCOME_USER, isVisible())
                        .forNoMoreThan(Parameters.DEFAULT_TIMEOUT_SECONDS).seconds());
    }

    public static Performable submitStoredCredentials() {
        return Task.where("{0} inicia sesion en el modal abierto con credenciales registradas", actor -> {
            CredentialManager.UserCredentials credentials = CredentialManager.getStoredCredentials();
            actor.attemptsTo(
                    enterCredentials(credentials.username(), credentials.password()),
                    submitAndWaitForWelcome());
        });
    }

    public static Performable withStoredCredentials() {
        return Task.where("{0} inicia sesion con las credenciales registradas", actor -> {
            CredentialManager.UserCredentials credentials = CredentialManager.getStoredCredentials();
            actor.attemptsTo(
                    openModal(),
                    enterCredentials(credentials.username(), credentials.password()),
                    submitAndWaitForWelcome());
        });
    }
}
