package abstracta.opencart.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.annotations.Step;
import net.thucydides.core.pages.PageObject;

import static net.serenitybdd.screenplay.Tasks.instrumented;

@DefaultUrl("/")
public class OpenApplication extends PageObject implements Task {

    @Step("{0} abre el navegador en la página principal de Opencart Abstracta")
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Open.browserOn().the(OpenApplication.class)
        );
    }

    public static OpenApplication onTheHomePage() {
        return instrumented(OpenApplication.class);
    }
}
