package ch.supsi.project.frontend.model;

import org.junit.jupiter.api.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class UserPreferencesTest {

    private UserPreferences userPreferences;
    private final Path preferencesFilePath = Path.of(System.getProperty("user.home"), ".osPreference", "preferences.properties");

    @BeforeEach
    void setUp() throws IOException {
        deletePreferencesFile();
        resetSingletonInstance();
        userPreferences = UserPreferences.getInstance();
    }

    @AfterEach
    void tearDown() throws IOException {
        deletePreferencesFile();
        resetSingletonInstance();
    }

    private void deletePreferencesFile() throws IOException {
        if (Files.exists(preferencesFilePath)) {
            Files.delete(preferencesFilePath);
        }
    }

    private void resetSingletonInstance() {
        try {
            var instanceField = UserPreferences.class.getDeclaredField("preferences");
            instanceField.setAccessible(true);
            instanceField.set(null, null);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Failed to reset UserPreferences singleton instance", e);
        }
    }

    @Test
    void testGetInstance_createsSingletonInstance() {
        UserPreferences firstInstance = UserPreferences.getInstance();
        UserPreferences secondInstance = UserPreferences.getInstance();
        assertSame(firstInstance, secondInstance, "UserPreferences should be a singleton");
    }

    @Test
    void testPreferencesFileIsCreated() {
        assertTrue(Files.exists(preferencesFilePath), "Preferences file should be created");
    }

    @Test
    void testSaveAndLoadLocale() {
        userPreferences.setLocale(Locale.FRANCE);
        UserPreferences reloadedPreferences = UserPreferences.getInstance();

        assertEquals(Locale.FRANCE, reloadedPreferences.getLocale(), "Saved locale should persist between instances");
    }
}
