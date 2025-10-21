package abstracta.opencart.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class OpenCartPage {

    // --- Elementos de Búsqueda y Añadir al Carrito ---
    public static final Target CAMPO_BUSQUEDA = Target.the("Campo de búsqueda")
            .located(By.name("search"));

    public static final Target BOTON_BUSQUEDA = Target.the("Botón de búsqueda")
            .located(By.cssSelector("#search button"));

    public static final Target LINK_PRODUCTO = Target.the("Link del producto {0}")
            .locatedBy("//a[text()='{0}']");

    public static final Target BOTON_ADD_TO_CART = Target.the("Botón Añadir al carrito")
            .located(By.id("button-cart"));

    // --- Elementos del Carrito ---
    public static final Target BOTON_CARRITO_DROPDOWN = Target.the("Botón de carrito desplegable")
            .located(By.id("cart"));

    public static final Target LINK_VIEW_CART = Target.the("Link Ver Carrito")
            .locatedBy("//*[@id='cart']/ul/li[2]/div/p/a[1]");

    // --- Elementos de Checkout ---
    public static final Target BOTON_CHECKOUT = Target.the("Botón de Checkout")
            .located(By.xpath("//a[text()='Checkout']"));

    public static final Target OPCION_GUEST_CHECKOUT = Target.the("Opción de Checkout de Invitado")
            .located(By.xpath("//input[@value='guest']"));

    public static final Target BOTON_CONTINUAR_CHECKOUT = Target.the("Botón Continuar")
            .located(By.id("button-account"));

    // --- Formulario de Datos Personales ---
    public static final Target CAMPO_NOMBRE = Target.the("Campo Nombre")
            .located(By.id("input-payment-firstname"));
    public static final Target CAMPO_APELLIDO = Target.the("Campo Apellido")
            .located(By.id("input-payment-lastname"));
    public static final Target CAMPO_EMAIL = Target.the("Campo E-Mail")
            .located(By.id("input-payment-email"));
    public static final Target CAMPO_TELEFONO = Target.the("Campo Teléfono")
            .located(By.id("input-payment-telephone"));
    public static final Target CAMPO_DIRECCION_1 = Target.the("Campo Dirección 1")
            .located(By.id("input-payment-address-1"));
    public static final Target CAMPO_CIUDAD = Target.the("Campo Ciudad")
            .located(By.id("input-payment-city"));
    public static final Target CAMPO_CODIGO_POSTAL = Target.the("Campo Código Postal")
            .located(By.id("input-payment-postcode"));
    public static final Target DROPDOWN_PAIS = Target.the("Dropdown País")
            .located(By.id("input-payment-country"));
    public static final Target DROPDOWN_REGION = Target.the("Dropdown Región")
            .located(By.id("input-payment-zone"));

    public static final Target BOTON_CONTINUAR_DETALLES = Target.the("Botón Continuar detalles facturación")
            .located(By.id("button-guest"));

    // --- Elementos de Envío y Pago ---
    public static final Target CAMPO_COMENTARIOS = Target.the("Campo Comentarios")
            .located(By.tagName("textarea"));

    public static final Target BOTON_CONTINUAR_ENVIO = Target.the("Botón Continuar Método Envío")
            .located(By.id("button-shipping-method"));

    public static final Target CHECKBOX_TERMINOS = Target.the("Checkbox Términos y Condiciones")
            .located(By.name("agree"));

    public static final Target BOTON_CONTINUAR_PAGO = Target.the("Botón Continuar Método Pago")
            .located(By.id("button-payment-method"));

    public static final Target BOTON_CONFIRMAR_ORDEN = Target.the("Botón Confirmar Orden")
            .located(By.id("button-confirm"));

    // --- Elementos de Verificación ---
    public static final Target ETIQUETA_TOTAL = Target.the("Etiqueta Total")
            .locatedBy("//strong[text()='Total:']");

    public static final Target CONTENEDOR_CONFIRMACION = Target.the("Contenedor de Confirmación")
            .located(By.id("content"));
}
