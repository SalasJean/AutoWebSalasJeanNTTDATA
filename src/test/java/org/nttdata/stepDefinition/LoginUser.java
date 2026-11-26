package org.nttdata.stepDefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;
import org.nttdata.Questions.CurrentPageUrl;
import org.nttdata.Questions.ResponseCode;
import org.nttdata.Questions.WelcomeUserMessage;
import org.nttdata.Tasks.LogIn;
import org.nttdata.Tasks.NavigateHome;
import org.nttdata.Tasks.SignUp;
import org.nttdata.Utils.CredentialManager;
import org.nttdata.Utils.Parameters;
import org.nttdata.Utils.PreAndProsCondition;
import org.nttdata.Utils.ScreenShot;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.thucydides.core.webdriver.ThucydidesWebDriverSupport.getDriver;
import static org.hamcrest.CoreMatchers.containsString;
import static org.hamcrest.CoreMatchers.equalTo;

public class LoginUser {

    @Given("el usuario abre la aplicacion Demoblaze para logearse")
    public void elUsuarioAbreLaAplicacionDemoblazeParaLogearse() {
        OnStage.theActorCalled("usuario").attemptsTo(NavigateHome.theHomePage());
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.getCurrentEvidenceFolder(), "inicio_demoblaze");
    }

    @Given("existe un usuario nuevo registrado con credenciales validas desde la configuracion")
    public void existeUnUsuarioNuevoRegistradoConCredencialesValidasDesdeLaConfiguracion() {
        theActorInTheSpotlight().attemptsTo(SignUp.registerGeneratedUser());
    }

    @When("el usuario abre el modal de Login")
    public void elUsuarioAbreElModalDeLogin() {
        theActorInTheSpotlight().attemptsTo(LogIn.openModal());
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.getCurrentEvidenceFolder(), "modal_login");
    }

    @And("inicia sesion con las mismas credenciales registradas")
    public void iniciaSesionConLasMismasCredencialesRegistradas() {
        theActorInTheSpotlight().attemptsTo(LogIn.submitStoredCredentials());
    }

    @Then("el navbar debe mostrar el saludo de bienvenida con el usuario registrado")
    public void elNavbarDebeMostrarElSaludoDeBienvenidaConElUsuarioRegistrado() {
        CredentialManager.UserCredentials credentials = CredentialManager.getStoredCredentials();
        theActorInTheSpotlight().should(
                seeThat(WelcomeUserMessage.text(), equalTo("Welcome " + credentials.username())));
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.getCurrentEvidenceFolder(), "saludo_bienvenida");
    }

    @And("al navegar a la pagina principal la URL debe corresponder a index.html")
    public void alNavegarALaPaginaPrincipalLaURLDebeCorresponderAIndexHtml() {
        theActorInTheSpotlight().attemptsTo(NavigateHome.viaNavbar());
        theActorInTheSpotlight().should(
                seeThat(CurrentPageUrl.value(), containsString(Parameters.INDEX_URL_SUFFIX)));
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.getCurrentEvidenceFolder(), "home_autenticado");
    }

    @When("el usuario abre el modal de Login de Demoblaze")
    public void elUsuarioAbreElModalDeLoginDeDemoblaze() {
        theActorInTheSpotlight().attemptsTo(LogIn.openModal());
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.getCurrentEvidenceFolder(), "modal_login");
    }

    @And("ingresa en Login el usuario {string} y contrasena {string}")
    public void ingresaEnLoginElUsuarioYContrasena(String username, String password) {
        theActorInTheSpotlight().attemptsTo(LogIn.enterCredentials(username, password));
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.getCurrentEvidenceFolder(), "datos_login");
    }

    @And("confirma el inicio de sesion en Login")
    public void confirmaElInicioDeSesionEnLogin() {
        theActorInTheSpotlight().attemptsTo(LogIn.submit());
    }

    @Then("debe mostrarse la alerta de js con el mensaje {string}")
    public void debeMostrarseLaAlertaDeJsConElMensaje(String expectedMessage) {
        theActorInTheSpotlight().should(
                seeThat(ResponseCode.alertMessage(), equalTo(expectedMessage)));
    }
}
