package ch.supsi.project.frontend.model;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Locale;
import java.util.Properties;

public class UserPreferences implements LocalePreferencesHandler, PreferencesDirectoryHandler {

    private static final Path defaultPreferencesPath;

    static {
        try {
            InputStream resourceStream = UserPreferences.class.getClassLoader().getResourceAsStream("project.properties");
            if (resourceStream == null) {
                throw new IllegalStateException("Resource 'project.properties' not found");
            }
            Path tempFile = Files.createTempFile("project", ".properties");
            Files.copy(resourceStream, tempFile, StandardCopyOption.REPLACE_EXISTING);
            resourceStream.close();

            defaultPreferencesPath = tempFile;
        } catch (Exception e) {
            throw new IllegalStateException("Failed to load default preferences path", e);
        }
    }

    private static final String userHomeDirectory = System.getProperty("user.home");
    private static final String preferencesDirectory = ".osPreference";
    private static final String preferencesFile = "preferences.properties";

    private static UserPreferences preferences;
    private static Properties properties;

    protected UserPreferences() {
        properties = getPreferences();
    }

    public static UserPreferences getInstance() {
        if (preferences == null) {
            preferences = new UserPreferences();
        }
        return preferences;
    }

    private void createUserPreferencesFile(Properties defaultProperties) {
        if (defaultProperties == null) {
            return;
        }

        if (!userPreferencesDirectoryExists()) {
            createUserPreferencesDirectory();
        }

        if (!userPreferencesFileExists()) {
            try (var outputStream = Files.newOutputStream(getUserPreferencesFilePath())) {
                defaultProperties.store(outputStream, null);
            } catch (IOException e) {
                System.err.println("Failed to create preferences file: " + e.getMessage());
            }
        }
    }

    private Properties loadDefaultPreferences() {
        Properties defaultPreferences = new Properties();
        try (var inputStream = Files.newInputStream(defaultPreferencesPath)) {
            defaultPreferences.load(inputStream);
        } catch (IOException e) {
            System.err.println("Failed to load default preferences: " + e.getMessage());
        }
        return defaultPreferences;
    }

    private boolean userPreferencesDirectoryExists() {
        return Files.exists(getUserDefaultDirectoryPath());
    }

    private void createUserPreferencesDirectory() {
        try {
            Files.createDirectories(getUserDefaultDirectoryPath());
        } catch (IOException e) {
            System.err.println("Failed to create preferences directory: " + e.getMessage());
        }
    }

    private Path getUserPreferencesFilePath() {
        return Path.of(userHomeDirectory, preferencesDirectory, preferencesFile);
    }

    private boolean userPreferencesFileExists() {
        return Files.exists(getUserPreferencesFilePath());
    }

    private Properties loadPreferences(Path path) {
        Properties preferences = new Properties();
        try (var inputStream = Files.newInputStream(path)) {
            preferences.load(inputStream);
        } catch (IOException e) {
            System.err.println("Failed to load preferences file: " + e.getMessage());
        }
        return preferences;
    }

    private Properties getPreferences() {
        if (properties != null) {
            return properties;
        }

        if (userPreferencesFileExists()) {
            properties = loadPreferences(getUserPreferencesFilePath());
            return properties;
        }

        properties = loadDefaultPreferences();
        createUserPreferencesFile(properties);

        return properties;
    }

    private void savePreferences() {
        try (var outputStream = Files.newOutputStream(getUserPreferencesFilePath())) {
            properties.store(outputStream, null);
        } catch (IOException e) {
            System.err.println("Failed to save preferences: " + e.getMessage());
        }
    }

    @Override
    public Locale getLocale() {
        String language = properties.getProperty("language");
        return (language == null) ? Locale.US : Locale.forLanguageTag(language);
    }

    @Override
    public void setLocale(Locale locale) {
        properties.setProperty("language", locale.toLanguageTag());
        savePreferences();
    }

    @Override
    public Path getUserDefaultDirectoryPath() {
        return Path.of(userHomeDirectory, preferencesDirectory);
    }
}
