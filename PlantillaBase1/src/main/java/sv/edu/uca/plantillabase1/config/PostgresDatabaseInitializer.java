package sv.edu.uca.plantillabase1.config;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

/**
 * Crea la base de datos PostgreSQL antes de que Spring Boot inicialice JPA.
 *
 * Hibernate con ddl-auto=update crea tablas, pero PostgreSQL exige que la base
 * de datos ya exista. Por eso este inicializador se ejecuta desde main().
 */
public final class PostgresDatabaseInitializer {

    private static final String DB_URL_KEY = "DB_URL";
    private static final String DB_USERNAME_KEY = "DB_USERNAME";
    private static final String DB_PASSWORD_KEY = "DB_PASSWORD";
    private static final String DEFAULT_MAINTENANCE_DATABASE = "postgres";

    private PostgresDatabaseInitializer() {
    }

    public static void createDatabaseIfMissing() {
        Map<String, String> environment = loadEnvironment();

        String databaseUrl = environment.get(DB_URL_KEY);
        String username = environment.get(DB_USERNAME_KEY);
        String password = environment.get(DB_PASSWORD_KEY);

        if (isBlank(databaseUrl) || isBlank(username)) {
            return;
        }

        DatabaseInfo databaseInfo = parseDatabaseUrl(databaseUrl);

        if (DEFAULT_MAINTENANCE_DATABASE.equals(databaseInfo.databaseName())) {
            return;
        }

        validateDatabaseName(databaseInfo.databaseName());

        try (Connection connection = DriverManager.getConnection(
                databaseInfo.maintenanceUrl(),
                username,
                password
        )) {
            if (!databaseExists(connection, databaseInfo.databaseName())) {
                createDatabase(connection, databaseInfo.databaseName());
                System.out.println("Database created: " + databaseInfo.databaseName());
            }
        } catch (SQLException exception) {
            throw new IllegalStateException(
                    "Could not create PostgreSQL database '" + databaseInfo.databaseName()
                            + "'. Check DB_URL, DB_USERNAME, DB_PASSWORD and PostgreSQL server.",
                    exception
            );
        }
    }

    private static Map<String, String> loadEnvironment() {
        Map<String, String> values = new HashMap<>(System.getenv());
        Path envPath = Path.of(".env");

        if (!Files.exists(envPath)) {
            return values;
        }

        try {
            Files.readAllLines(envPath).stream()
                    .map(String::trim)
                    .filter(line -> !line.isBlank())
                    .filter(line -> !line.startsWith("#"))
                    .forEach(line -> {
                        int separatorIndex = line.indexOf('=');
                        if (separatorIndex > 0) {
                            String key = line.substring(0, separatorIndex).trim();
                            String value = line.substring(separatorIndex + 1).trim();
                            values.putIfAbsent(key, value);
                        }
                    });
        } catch (IOException exception) {
            throw new IllegalStateException("Could not read .env file", exception);
        }

        return values;
    }

    private static DatabaseInfo parseDatabaseUrl(String databaseUrl) {
        String query = "";
        String urlWithoutQuery = databaseUrl;
        int queryIndex = databaseUrl.indexOf('?');

        if (queryIndex >= 0) {
            query = databaseUrl.substring(queryIndex);
            urlWithoutQuery = databaseUrl.substring(0, queryIndex);
        }

        int lastSlashIndex = urlWithoutQuery.lastIndexOf('/');

        if (lastSlashIndex < 0 || lastSlashIndex == urlWithoutQuery.length() - 1) {
            throw new IllegalStateException("DB_URL must include a database name: " + databaseUrl);
        }

        String baseUrl = urlWithoutQuery.substring(0, lastSlashIndex + 1);
        String databaseName = urlWithoutQuery.substring(lastSlashIndex + 1);
        String maintenanceUrl = baseUrl + DEFAULT_MAINTENANCE_DATABASE + query;

        return new DatabaseInfo(databaseName, maintenanceUrl);
    }

    private static boolean databaseExists(Connection connection, String databaseName) throws SQLException {
        String sql = "select 1 from pg_database where datname = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, databaseName);

            try (ResultSet resultSet = statement.executeQuery()) {
                return resultSet.next();
            }
        }
    }

    private static void createDatabase(Connection connection, String databaseName) throws SQLException {
        try (Statement statement = connection.createStatement()) {
            statement.executeUpdate("create database " + quoteIdentifier(databaseName));
        }
    }

    private static String quoteIdentifier(String identifier) {
        return "\"" + identifier.replace("\"", "\"\"") + "\"";
    }

    private static void validateDatabaseName(String databaseName) {
        if (!databaseName.matches("[A-Za-z0-9_]+")) {
            throw new IllegalStateException(
                    "Database name must only contain letters, numbers or underscores: " + databaseName
            );
        }
    }

    private static boolean isBlank(String value) {
        return value == null || value.isBlank();
    }

    private record DatabaseInfo(String databaseName, String maintenanceUrl) {
    }
}
