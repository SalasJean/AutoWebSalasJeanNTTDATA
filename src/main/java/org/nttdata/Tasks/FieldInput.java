package org.nttdata.Tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Clear;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.nttdata.Utils.Parameters;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public final class FieldInput {
//para mantener la usavilidad limpia ya demas trbajar siempre con datos atomicos se usa metoos para evitar que se quede informacion en los inputs
    private FieldInput() {
    }

    public static Performable enterOrClear(Target target, String value) {
        if (value == null || value.isEmpty()) {
            return Task.where("{0} limpia el campo " + target.getName(),
                    WaitUntil.the(target, isVisible())
                            .forNoMoreThan(Parameters.DEFAULT_TIMEOUT_SECONDS).seconds(),
                    Clear.field(target));
        }
        return Task.where("{0} ingresa valor en " + target.getName(),
                WaitUntil.the(target, isVisible())
                        .forNoMoreThan(Parameters.DEFAULT_TIMEOUT_SECONDS).seconds(),
                Clear.field(target),
                Enter.theValue(value).into(target));
    }
}
