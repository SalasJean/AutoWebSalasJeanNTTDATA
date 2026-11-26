package org.nttdata.Utils;

import net.serenitybdd.core.Serenity;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;

public final class AlertState {

    private static final String SESSION_ALERT_CONSUMED = "demoblaze.alert.consumed";

    private AlertState() {
    }

    public static void markConsumed() {
        Serenity.setSessionVariable(SESSION_ALERT_CONSUMED).to(Boolean.TRUE);
    }

    public static void reset() {
        Serenity.setSessionVariable(SESSION_ALERT_CONSUMED).to(Boolean.FALSE);
    }

    public static Performable resetAction() {
        return new Performable() {
            @Override
            public <T extends Actor> void performAs(T actor) {
                reset();
            }
        };
    }

    public static boolean wasConsumed() {
        Boolean value = Serenity.sessionVariableCalled(SESSION_ALERT_CONSUMED);
        return Boolean.TRUE.equals(value);
    }
}
