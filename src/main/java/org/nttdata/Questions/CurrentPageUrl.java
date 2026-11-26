package org.nttdata.Questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

public final class CurrentPageUrl {

    private CurrentPageUrl() {
    }
//donde nos econtramos?
    public static Question<String> value() {
        return actor -> BrowseTheWeb.as(actor).getDriver().getCurrentUrl();
    }
}
