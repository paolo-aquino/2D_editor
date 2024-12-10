package ch.supsi.project.frontend.model;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.Objects;
import java.util.Properties;

public class UserPreferences implements LocalePreferencesHandler, PreferencesDirectoryHandler {

    private static final Path defaultPreferencesPath;
    static {
        try {
            defaultPreferencesPath = Path.of(Objects.requireNonNull(UserPreferences.class.getClassLoader().getResource("project.properties")).toURI());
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
            this.createUserPreferencesDirectory();
        }

        if (!userPreferencesFileExists()) {
            try {
                FileOutputStream outputStream = new FileOutputStream(String.valueOf(this.getUserPreferencesFilePath()));
                defaultProperties.store(outputStream, null);
            } catch (IOException ignoredForDemoPurposes) {
            }
        }

    }

    private Properties loadDefaultPreferences() {
        Properties defaultPreferences = new Properties();
        try {
            defaultPreferences.load(Files.newInputStream(defaultPreferencesPath));
        } catch (IOException ignored) {}
        return defaultPreferences;
    }

    private boolean userPreferencesDirectoryExists() {
        return Files.exists(this.getUserDefaultDirectoryPath());
    }

    private void createUserPreferencesDirectory() {
        try {
            Files.createDirectories(this.getUserDefaultDirectoryPath());

        } catch (IOException ignoredForDemoPurposes) {
            //do nothing
        }

    }

    private Path getUserPreferencesFilePath() {
        return Path.of(userHomeDirectory, preferencesDirectory, preferencesFile);
    }

    private boolean userPreferencesFileExists() {
        return Files.exists(this.getUserPreferencesFilePath());
    }

    private Properties loadPreferences(Path path) {
        Properties preferences = new Properties();
        try {
            preferences.load(new FileInputStream(String.valueOf(path)));

        } catch (IOException ignoredForDemoPurposes) {
            return null;
        }
        return preferences;
    }

    private Properties getPreferences() {
        if (properties != null) {
            return properties;
        }

        if (userPreferencesFileExists()) {
            properties = this.loadPreferences(this.getUserPreferencesFilePath());
            return properties;
        }

        properties = this.loadDefaultPreferences();
        this.createUserPreferencesFile(properties);

        return properties;
    }

    private void savePreferences() {
        try (FileOutputStream outputStream = new FileOutputStream(String.valueOf(this.getUserPreferencesFilePath()))) {
            properties.store(outputStream, null);
        } catch (IOException ignoredForDemoPurposes) {
        }
    }

    @Override
    public Locale getLocale() {
        String language = properties.getProperty("language");

        Locale fallBack = Locale.US;

        return language == null ? fallBack : Locale.forLanguageTag(language);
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