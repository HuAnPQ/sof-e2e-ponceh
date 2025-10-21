package abstracta.opencart.questions;

import abstracta.opencart.ui.OpenCartPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.TextContent;
import net.serenitybdd.annotations.Step;

public class OrderConfirmation implements Question<String> {

    @Step("{0} verifica el mensaje de confirmación de la orden")
    @Override
    public String answeredBy(Actor actor) {
        return TextContent.of(OpenCartPage.CONTENEDOR_CONFIRMACION).answeredBy(actor);
    }

    public static OrderConfirmation message() {
        return new OrderConfirmation();
    }
}
