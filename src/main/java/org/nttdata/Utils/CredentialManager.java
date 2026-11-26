package org.nttdata.Utils;

import net.serenitybdd.core.Serenity;
import net.thucydides.model.environment.SystemEnvironmentVariables;
import net.thucydides.model.util.EnvironmentVariables;

import java.util.UUID;

public final class CredentialManager {
 //estamos ubnsado variables de entorno para evitar fiñtracion de datos sensibles ademas de
    //tener el proyecto siempre mantenible y escalable de donde viene la data? pues de la configuracion de serenity.conf
    private static final String SESSION_USERNAME = "demoblaze.username";
    private static final String SESSION_PASSWORD = "demoblaze.password";
    private static final String PROP_USER_PREFIX = "demoblaze.user.prefix";
    private static final String PROP_USER_PASSWORD = "demoblaze.user.password";
    private static final String DEFAULT_PREFIX = "qa_salas_";
    private static final String DEFAULT_PASSWORD = "ClaveDemo123!";

    private CredentialManager() {
    }

    public static UserCredentials generateAndStoreCredentials() {
        EnvironmentVariables env = SystemEnvironmentVariables.currentEnvironmentVariables();
        String prefix = env.getProperty(PROP_USER_PREFIX, DEFAULT_PREFIX);
        String password = env.getProperty(PROP_USER_PASSWORD, DEFAULT_PASSWORD);
        String uniqueSuffix = UUID.randomUUID().toString().replace("-", "").substring(0, 8);
        String username = prefix + System.currentTimeMillis() + "_" + uniqueSuffix;

        Serenity.setSessionVariable(SESSION_USERNAME).to(username);
        Serenity.setSessionVariable(SESSION_PASSWORD).to(password);
        return new UserCredentials(username, password);
    }

    public static UserCredentials getStoredCredentials() {
        String username = Serenity.sessionVariableCalled(SESSION_USERNAME);
        String password = Serenity.sessionVariableCalled(SESSION_PASSWORD);
        if (username == null || password == null) {
            throw new IllegalStateException("No existen credenciales generadas en la sesion actual.");
        }
        return new UserCredentials(username, password);
    }

    public record UserCredentials(String username, String password) {
    }
}
