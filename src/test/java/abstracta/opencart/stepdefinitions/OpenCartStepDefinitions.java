package abstracta.opencart.stepdefinitions;

import abstracta.opencart.questions.OrderConfirmation;
import abstracta.opencart.tasks.CompleteGuestCheckout;
import abstracta.opencart.tasks.OpenApplication;
import abstracta.opencart.tasks.SearchAndAddToCart;
import abstracta.opencart.ui.OpenCartPage;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.questions.Visibility;
import org.openqa.selenium.WebDriver;

import static net.serenitybdd.screenplay.EventualConsequence.eventually;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.is;

public class OpenCartStepDefinitions {

    @Managed(driver = "chrome")
    private WebDriver browser;

    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Given("el actor {word} abre la página de Opencart Abstracta")
    public void elActorAbreLaPaginaDeOpencartAbstracta(String actorName) {
        theActorCalled(actorName).can(BrowseTheWeb.with(browser));
        theActorInTheSpotlight().attemptsTo(
                OpenApplication.onTheHomePage()
        );
    }

    @When("agrega los productos {string} y {string} al carrito")
    public void agregaLosProductosAlCarrito(String producto1, String producto2) {
        theActorInTheSpotlight().attemptsTo(
                SearchAndAddToCart.products(producto1, producto2)
        );
    }

    @When("visualiza el carrito")
    public void visualizaElCarrito() {
        theActorInTheSpotlight().attemptsTo(
                Click.on(OpenCartPage.BOTON_CARRITO_DROPDOWN),
                Click.on(OpenCartPage.LINK_VIEW_CART)
        );

        theActorInTheSpotlight().should(
                seeThat(Visibility.of(OpenCartPage.ETIQUETA_TOTAL), is(true))
        );

        theActorInTheSpotlight().attemptsTo(
                Click.on(OpenCartPage.BOTON_CHECKOUT)
        );
    }

    @When("completa la compra como invitado con datos personales y de envío")
    public void completaLaCompraComoInvitado() {
        theActorInTheSpotlight().attemptsTo(
                CompleteGuestCheckout.withDetails()
        );
    }

    @Then("debe ver el mensaje de confirmación {string}")
    public void debeVerElMensajeDeConfirmacion(String expectedMessage) {
        theActorInTheSpotlight().should(
                eventually(
                        seeThat("el mensaje de confirmación de la orden",
                                OrderConfirmation.message(),
                                containsString(expectedMessage))
                )
        );
    }
}
