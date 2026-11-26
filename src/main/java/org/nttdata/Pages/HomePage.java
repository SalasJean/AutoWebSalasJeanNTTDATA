package org.nttdata.Pages;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.By;

@DefaultUrl("https://www.demoblaze.com/")
public class HomePage extends PageObject {

    public static final Target LNK_HOME = Target.the("Enlace Home en la barra de navegacion")
            .located(By.cssSelector("a.nav-link[href='index.html']"));

    public static final Target BTN_SIGN_UP = Target.the("Boton Sign up en el navbar")
            .located(By.id("signin2"));

    public static final Target BTN_LOGIN = Target.the("Boton Log in en el navbar")
            .located(By.id("login2"));

    public static final Target BTN_CART = Target.the("Boton Cart en el navbar")
            .located(By.id("cartur"));

    //recuerda que lbl son etiquetas
    public static final Target LBL_WELCOME_USER = Target.the("Saludo de usuario autenticado")
            .located(By.id("nameofuser"));

    public static final Target CATALOG_CONTAINER = Target.the("Contenedor del catalogo de productos")
            .located(By.id("tbodyid"));

    public static final Target CATEGORY_OPTION = Target.the("Opcion de categoria {0}")
            .locatedBy("//a[@id='itemc' and normalize-space()='{0}']");

    public static final Target PRODUCT_CARD = Target.the("Tarjeta del producto {0}")
            .locatedBy("//div[@id='tbodyid']//h4[contains(@class,'card-title')]//a[normalize-space()='{0}']");
}
