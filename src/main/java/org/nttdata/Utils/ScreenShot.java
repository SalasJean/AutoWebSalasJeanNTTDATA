package org.nttdata.Utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.imageio.ImageIO;
import java.awt.AWTException;
import java.awt.HeadlessException;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class ScreenShot {

    private static final Logger LOGGER = LoggerFactory.getLogger(ScreenShot.class);
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy_HH-mm-ss");
    private static final int ALERT_RENDER_DELAY_MS = 450;

    private ScreenShot() {
    }

    public static Path captureScreenshot(WebDriver driver, Path folder, String screenName) {
        if (driver == null || folder == null) {
            return null;
        }
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        Path targetPath = buildScreenshotPath(folder, screenName);
        try {
            Files.createDirectories(folder);
            FileHandler.copy(src, targetPath.toFile());
            return targetPath;
        } catch (IOException e) {
            LOGGER.warn("No se pudo guardar la captura de pantalla en {}: {}", targetPath, e.getMessage());
            return null;
        }
    }

    public static Path captureAlertScreenshot(Path folder, String screenName) {
        if (folder == null) {
            return null;
        }
        Path targetPath = buildScreenshotPath(folder, screenName);
        try {
            Files.createDirectories(folder);
            Robot robot = new Robot();
            robot.delay(ALERT_RENDER_DELAY_MS);
            Rectangle screenRect = new Rectangle(Toolkit.getDefaultToolkit().getScreenSize());
            BufferedImage capture = robot.createScreenCapture(screenRect);
            ImageIO.write(capture, "png", targetPath.toFile());
            return targetPath;
        } catch (AWTException | HeadlessException | IOException e) {
            LOGGER.warn("No se pudo capturar la pantalla de la alerta en {}: {}", targetPath, e.getMessage());
            return null;
        }
    }

    public static String getCurrentDateTime() {
        return LocalDateTime.now().format(DATE_TIME_FORMATTER);
    }

    public static Path createEvidenceFolder(String rootFolder, String folderName) {
        Path folderPath = Paths.get(System.getProperty("user.dir"), rootFolder, folderName);
        try {
            Files.createDirectories(folderPath);
        } catch (IOException e) {
            LOGGER.warn("No se pudo crear la carpeta de evidencias {}: {}", folderPath, e.getMessage());
        }
        return folderPath;
    }

    public static String sanitizeFileName(String rawName) {
        if (rawName == null || rawName.isBlank()) {
            return "sin_nombre";
        }
        return rawName.replaceAll("[\\\\/:*?\"<>|]", "_").trim();
    }

    private static Path buildScreenshotPath(Path folder, String screenName) {
        String safeScreenName = sanitizeFileName(screenName);
        return folder.resolve("evidencia_" + getCurrentDateTime() + "_" + safeScreenName + ".png");
    }
}
