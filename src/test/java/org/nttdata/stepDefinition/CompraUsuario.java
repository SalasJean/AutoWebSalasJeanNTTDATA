package org.nttdata.stepDefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.nttdata.Pages.HomePage;
import org.nttdata.Questions.CartProductList;
import org.nttdata.Questions.CurrentPageUrl;
import org.nttdata.Questions.OrderConfirmation;
import org.nttdata.Questions.ResponseCode;
import org.nttdata.Tasks.AcceptAlert;
import org.nttdata.Tasks.Catalog;
import org.nttdata.Tasks.CheckoutOrder;
import org.nttdata.Tasks.LogIn;
import org.nttdata.Tasks.NavigateHome;
import org.nttdata.Tasks.ShoppingCart;
import org.nttdata.Tasks.SignUp;
import org.nttdata.Utils.Parameters;
import org.nttdata.Utils.PreAndProsCondition;
import org.nttdata.Utils.ScreenShot;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static net.thucydides.core.webdriver.ThucydidesWebDriverSupport.getDriver;
import static org.hamcrest.CoreMatchers.containsString;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.hasItem;

public class CompraUsuario {

    @Given("el usuario abre la aplicacion Demoblaze para comprar")
    public void elUsuarioAbreLaAplicacionDemoblazeParaComprar() {
        OnStage.theActorCalled("usuario").attemptsTo(NavigateHome.theHomePage());
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.getCurrentEvidenceFolder(), "inicio_demoblaze");
    }

    @And("existe un usuario nuevo registrado con credenciales validas")
    public void existeUnUsuarioNuevoRegistradoConCredencialesValidas() {
        theActorInTheSpotlight().attemptsTo(SignUp.registerGeneratedUser());
    }

    @And("el usuario inicia sesion con las mismas credenciales registradas")
    public void elUsuarioIniciaSesionConLasMismasCredencialesRegistradas() {
        theActorInTheSpotlight().attemptsTo(LogIn.withStoredCredentials());
    }

    @And("al navegar a la pagina principal la URL debe corresponder a index.html de demoblaze")
    public void alNavegarALaPaginaPrincipalLaURLDebeCorresponderAIndexHtmlDeDemoblaze() {
        theActorInTheSpotlight().attemptsTo(NavigateHome.viaNavbar());
        theActorInTheSpotlight().should(
                seeThat(CurrentPageUrl.value(), containsString(Parameters.INDEX_URL_SUFFIX)));
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.getCurrentEvidenceFolder(), "home_autenticado");
    }

    @When("selecciona la categoria {string}")
    public void seleccionaLaCategoria(String category) {
        theActorInTheSpotlight().attemptsTo(Catalog.selectCategory(category));
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.getCurrentEvidenceFolder(), "categoria_" + category);
    }

    @And("selecciona el producto {string}")
    public void seleccionaElProducto(String product) {
        theActorInTheSpotlight().attemptsTo(Catalog.selectProduct(product));
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.getCurrentEvidenceFolder(), "producto_" + product);
    }

    @And("agrega el producto al carrito")
    public void agregaElProductoAlCarrito() {
        theActorInTheSpotlight().attemptsTo(ShoppingCart.addSelectedProduct());
    }

    @Then("debe mostrarse la alerta con el mensaje de js {string}")
    public void debeMostrarseLaAlertaConElMensajeDeJs(String expectedMessage) {
        theActorInTheSpotlight().should(
                seeThat(ResponseCode.alertMessage(), equalTo(expectedMessage)));
    }

    @When("acepta la alerta actual de js")
    public void aceptaLaAlertaActualDeJs() {
        theActorInTheSpotlight().attemptsTo(AcceptAlert.now());
    }

    @And("accede al carrito de compras")
    public void accedeAlCarritoDeCompras() {
        theActorInTheSpotlight().attemptsTo(ShoppingCart.open());
    }

    @Then("debe visualizar el producto {string} listado en el carrito")
    public void debeVisualizarElProductoListadoEnElCarrito(String product) {
        theActorInTheSpotlight().should(
                seeThat(CartProductList.titles(), hasItem(product)));
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.getCurrentEvidenceFolder(), "carrito_producto");
    }

    @When("inicia la orden de compra con Place Order")
    public void iniciaLaOrdenDeCompraConPlaceOrder() {
        theActorInTheSpotlight().attemptsTo(CheckoutOrder.startPlaceOrder());
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.getCurrentEvidenceFolder(), "modal_orden_compra");
    }

    @And("completa el formulario de compra con nombre {string}, pais {string}, ciudad {string}, tarjeta {string}, mes {string} y anio {string}")
    public void completaElFormularioDeCompraConNombrePaisCiudadTarjetaMesYAnio(
            String name, String country, String city, String card, String month, String year) {
        theActorInTheSpotlight().attemptsTo(
                CheckoutOrder.fillOrderForm(name, country, city, card, month, year));
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.getCurrentEvidenceFolder(), "datos_orden_compra");
    }

    @And("confirma la compra con Purchase")
    public void confirmaLaCompraConPurchase() {
        theActorInTheSpotlight().attemptsTo(CheckoutOrder.confirmPurchase());
    }

    @Then("debe mostrarse la confirmacion {string} con el nombre {string}")
    public void debeMostrarseLaConfirmacionConElNombre(String expectedTitle, String expectedName) {
        theActorInTheSpotlight().should(
                seeThat(OrderConfirmation.title(), equalTo(expectedTitle)),
                seeThat(OrderConfirmation.details(), containsString(expectedName)));
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.getCurrentEvidenceFolder(), "confirmacion_compra");
    }

    @When("acepta el modal de confirmacion con OK")
    public void aceptaElModalDeConfirmacionConOK() {
        theActorInTheSpotlight().attemptsTo(CheckoutOrder.acceptConfirmationModal());
    }

    @Then("el flujo de compra finaliza correctamente")
    public void elFlujoDeCompraFinalizaCorrectamente() {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(HomePage.CATALOG_CONTAINER, isVisible())
                        .forNoMoreThan(Parameters.DEFAULT_TIMEOUT_SECONDS).seconds(),
                Ensure.that(HomePage.CATALOG_CONTAINER).isDisplayed());
        ScreenShot.captureScreenshot(getDriver(), PreAndProsCondition.getCurrentEvidenceFolder(), "compra_finalizada");
    }
}
