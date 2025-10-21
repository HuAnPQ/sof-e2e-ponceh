package abstracta.opencart.tasks;

import abstracta.opencart.ui.OpenCartPage;
import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.annotations.Step;
import net.thucydides.model.util.EnvironmentVariables;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class CompleteGuestCheckout implements Task {

    private EnvironmentVariables environmentVariables;

    public void setEnvironmentVariables(EnvironmentVariables environmentVariables) {
        this.environmentVariables = environmentVariables;
    }

    // Método que lee los datos desde serenity.conf. NO debe ser estático.
    private String getCheckoutData(String key) {
        if (environmentVariables == null) {
            throw new IllegalStateException("EnvironmentVariables no ha sido inyectado por Serenity.");
        }
        return EnvironmentSpecificConfiguration
                .from(environmentVariables)
                .getProperty("checkout.data." + key);
    }

    @Step("{0} completa la compra como invitado con datos personales y de envío")
    @Override
    public <T extends Actor> void performAs(T actor) {

        final String FIRST_NAME = getCheckoutData("first.name");
        final String LAST_NAME = getCheckoutData("last.name");
        final String EMAIL = getCheckoutData("email");
        final String TELEPHONE = getCheckoutData("telephone");
        final String ADDRESS_1 = getCheckoutData("address1");
        final String CITY = getCheckoutData("city");
        final String POST_CODE = getCheckoutData("post.code");
        final String COUNTRY_ID = getCheckoutData("country.id");
        final String REGION_ID = getCheckoutData("region.id");
        final String COMMENT = getCheckoutData("comment");

        actor.attemptsTo(
                Click.on(OpenCartPage.OPCION_GUEST_CHECKOUT),
                Click.on(OpenCartPage.BOTON_CONTINUAR_CHECKOUT)
        );

        actor.attemptsTo(
                Enter.theValue(FIRST_NAME).into(OpenCartPage.CAMPO_NOMBRE),
                Enter.theValue(LAST_NAME).into(OpenCartPage.CAMPO_APELLIDO),
                Enter.theValue(EMAIL).into(OpenCartPage.CAMPO_EMAIL),
                Enter.theValue(TELEPHONE).into(OpenCartPage.CAMPO_TELEFONO),
                Enter.theValue(ADDRESS_1).into(OpenCartPage.CAMPO_DIRECCION_1),
                Enter.theValue(CITY).into(OpenCartPage.CAMPO_CIUDAD),
                Enter.theValue(POST_CODE).into(OpenCartPage.CAMPO_CODIGO_POSTAL),
                SelectFromOptions.byValue(COUNTRY_ID).from(OpenCartPage.DROPDOWN_PAIS),
                SelectFromOptions.byValue(REGION_ID).from(OpenCartPage.DROPDOWN_REGION),
                Click.on(OpenCartPage.BOTON_CONTINUAR_DETALLES)
        );

        actor.attemptsTo(
                Enter.theValue(COMMENT).into(OpenCartPage.CAMPO_COMENTARIOS),
                Click.on(OpenCartPage.BOTON_CONTINUAR_ENVIO),
                Scroll.to(OpenCartPage.CHECKBOX_TERMINOS),
                Click.on(OpenCartPage.CHECKBOX_TERMINOS),
                Click.on(OpenCartPage.BOTON_CONTINUAR_PAGO)
        );

        actor.attemptsTo(
                Click.on(OpenCartPage.BOTON_CONFIRMAR_ORDEN)
        );
    }

    public static CompleteGuestCheckout withDetails() {
        return instrumented(CompleteGuestCheckout.class);
    }
}
