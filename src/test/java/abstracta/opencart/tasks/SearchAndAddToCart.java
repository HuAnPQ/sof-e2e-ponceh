package abstracta.opencart.tasks;

import abstracta.opencart.ui.OpenCartPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.actions.DoubleClick;
import net.serenitybdd.annotations.Step;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class SearchAndAddToCart implements Task {

    private final String producto1;
    private final String producto2;

    public SearchAndAddToCart(String producto1, String producto2) {
        this.producto1 = producto1;
        this.producto2 = producto2;
    }

    @Step("{0} agrega los productos '#producto1' y '#producto2' al carrito")
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(producto1).into(OpenCartPage.CAMPO_BUSQUEDA),
                Click.on(OpenCartPage.BOTON_BUSQUEDA),
                Scroll.to(OpenCartPage.LINK_PRODUCTO.of(producto1)),
                Click.on(OpenCartPage.LINK_PRODUCTO.of(producto1)),
                Click.on(OpenCartPage.BOTON_ADD_TO_CART)
        );

        actor.attemptsTo(
                DoubleClick.on(OpenCartPage.CAMPO_BUSQUEDA),
                Enter.theValue(producto2).into(OpenCartPage.CAMPO_BUSQUEDA),
                Click.on(OpenCartPage.BOTON_BUSQUEDA),
                Scroll.to(OpenCartPage.LINK_PRODUCTO.of(producto2)),
                Click.on(OpenCartPage.LINK_PRODUCTO.of(producto2)),
                Click.on(OpenCartPage.BOTON_ADD_TO_CART)
        );
    }

    public static SearchAndAddToCart products(String producto1, String producto2) {
        return instrumented(SearchAndAddToCart.class, producto1, producto2);
    }
}
