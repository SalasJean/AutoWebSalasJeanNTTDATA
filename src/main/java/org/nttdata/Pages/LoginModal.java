package org.nttdata.Pages;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public final class LoginModal {

    public static final Target LOGIN_MODAL = Target.the("Modal de inicio de sesion Log in")
            .located(By.id("logInModal"));

    public static final Target INP_LOGIN_USERNAME = Target.the("Campo usuario en Log in")
            .located(By.id("loginusername"));

    public static final Target INP_LOGIN_PASSWORD = Target.the("Campo contrasena en Log in")
            .located(By.id("loginpassword"));

    public static final Target BTN_LOGIN_SUBMIT = Target.the("Boton confirmar inicio de sesion en Log in")
            .located(By.cssSelector("#logInModal button.btn-primary"));

    private LoginModal() {
    }
}
