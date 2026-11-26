package org.nttdata.Pages;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public final class OrderModal {
    //sirve como scaffolidng para llnar los datos de los formularios
    public static final Target ORDER_MODAL = Target.the("Modal de orden de compra")
            .located(By.id("orderModal"));

    public static final Target INP_NAME = Target.the("Campo Name en orden de compra")
            .located(By.id("name"));

    public static final Target INP_COUNTRY = Target.the("Campo Country en orden de compra")
            .located(By.id("country"));

    public static final Target INP_CITY = Target.the("Campo City en orden de compra")
            .located(By.id("city"));

    public static final Target INP_CARD = Target.the("Campo Credit card en orden de compra")
            .located(By.id("card"));

    public static final Target INP_MONTH = Target.the("Campo Month en orden de compra")
            .located(By.id("month"));

    public static final Target INP_YEAR = Target.the("Campo Year en orden de compra")
            .located(By.id("year"));

    public static final Target BTN_PURCHASE = Target.the("Boton Purchase en orden de compra")
            .located(By.cssSelector("#orderModal button.btn-primary"));

    private OrderModal() {
    }
}
