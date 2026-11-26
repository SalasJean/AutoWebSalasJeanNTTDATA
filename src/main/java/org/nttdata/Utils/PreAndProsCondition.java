package org.nttdata.Utils;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Path;

import static net.thucydides.core.webdriver.ThucydidesWebDriverSupport.getDriver;

public class PreAndProsCondition {

    private static final Logger LOGGER = LoggerFactory.getLogger(PreAndProsCondition.class);
    private static final ThreadLocal<Path> CURRENT_EVIDENCE_FOLDER = new ThreadLocal<>();

    @Before(order = 1)
    public void beforeScenario(Scenario scenario) {
        LOGGER.info("Iniciando escenario: {}", scenario.getName());
        OnStage.setTheStage(new OnlineCast());

        String safeName = ScreenShot.sanitizeFileName(scenario.getName());
        String folderName = ScreenShot.getCurrentDateTime() + "_" + safeName;
        CURRENT_EVIDENCE_FOLDER.set(ScreenShot.createEvidenceFolder(Parameters.EVIDENCE_ROOT_FOLDER, folderName));

        clearBrowserStorageIfHttpOrigin();
    }

    @After(order = 1)
    public void afterScenario(Scenario scenario) {
        LOGGER.info("Finalizando escenario: {} | Estado: {}", scenario.getName(), scenario.getStatus());
        CURRENT_EVIDENCE_FOLDER.remove();
    }

    public static Path getCurrentEvidenceFolder() {
        return CURRENT_EVIDENCE_FOLDER.get();
    }

    private void clearBrowserStorageIfHttpOrigin() {
        WebDriver driver = getDriver();
        if (driver == null) {
            return;
        }
        String currentUrl = driver.getCurrentUrl();
        if (currentUrl != null && currentUrl.startsWith("http")) {
            JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
            jsExecutor.executeScript("window.localStorage.clear(); window.sessionStorage.clear();");
        }
    }
}
