package org.nttdata.stepDefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.nttdata.Pages.HomePage;
import org.nttdata.Pages.SignupModal;
import org.nttdata.Questions.ResponseCode;
import org.nttdata.Tasks.AcceptAlert;
import org.nttdata.Tasks.NavigateHome;
import org.nttdata.Tasks.SignUp;
import org.nttdata.Utils.Parameters;
import org.nttdata.Utils.PreAndProsCondition;
import org.nttdata.Utils.ScreenShot;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isNotVisible;
import static net.thucydides.core.webdriver.ThucydidesWebDriverSupport.getDriver;
import static org.hamcrest.CoreMatchers.equalTo;

public class RegistrarUsuario {

    @Given("el usuario abre la aplicacion Demoblaze")
    public void elUsuarioAbreLaAplicacionDemoblaze() {
        OnStage.theActorCalled("usuario").attemptsTo(NavigateHome.theHomePage());
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.getCurrentEvidenceFolder(), "inicio_demoblaze");
    }

    @When("el usuario abre el modal de Sign up")
    public void elUsuarioAbreElModalDeSignUp() {
        theActorInTheSpotlight().attemptsTo(SignUp.openModal());
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.getCurrentEvidenceFolder(), "modal_signup");
    }

    @And("registra un usuario nuevo con credenciales validas generadas desde la configuracion")
    public void registraUnUsuarioNuevoConCredencialesValidasGeneradasDesdeLaConfiguracion() {
        theActorInTheSpotlight().attemptsTo(SignUp.submitGeneratedCredentials());
    }

    @Then("debe mostrarse la alerta con el mensaje {string}")
    public void debeMostrarseLaAlertaConElMensaje(String expectedMessage) {
        theActorInTheSpotlight().should(
                seeThat(ResponseCode.alertMessage(), equalTo(expectedMessage)));
    }

    @When("acepta la alerta actual")
    public void aceptaLaAlertaActual() {
        theActorInTheSpotlight().attemptsTo(AcceptAlert.now());
    }

    @Then("el registro finaliza correctamente sin errores")
    public void elRegistroFinalizaCorrectamenteSinErrores() {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(SignupModal.SIGNUP_MODAL, isNotVisible())
                        .forNoMoreThan(Parameters.DEFAULT_TIMEOUT_SECONDS).seconds(),
                Ensure.that(HomePage.CATALOG_CONTAINER).isDisplayed());
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.getCurrentEvidenceFolder(), "registro_finalizado");
    }

    @And("ingresa en Sign up el usuario {string} y contrasena {string}")
    public void ingresaEnSignUpElUsuarioYContrasena(String username, String password) {
        theActorInTheSpotlight().attemptsTo(SignUp.enterCredentials(username, password));
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.getCurrentEvidenceFolder(), "datos_signup");
    }

    @And("confirma el registro en Sign up")
    public void confirmaElRegistroEnSignUp() {
        theActorInTheSpotlight().attemptsTo(SignUp.submit());
    }
}
