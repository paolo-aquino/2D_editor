package ch.supsi.project.frontend.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class LocalizationModelTest {

    private LocalizationModel localizationModel;

    @BeforeEach
    void setUp() {
        localizationModel = LocalizationModel.getInstance();
        localizationModel.init("i18n/messages", new Locale("en", "US"));
    }

    @Test
    void testLocalize_existingKeys() {
        // Test valid keys
        assertEquals("Hello", localizationModel.localize("greeting"),
                "The key 'greeting' should return 'Hello' in en_US");
        assertEquals("Goodbye", localizationModel.localize("farewell"),
                "The key 'farewell' should return 'Goodbye' in en_US");
    }

    @Test
    void testLocalize_missingKey() {
        // Test invalid key
        String missingKey = "nonexistent.key";
        assertEquals(missingKey, localizationModel.localize(missingKey),
                "Missing key should return the key itself");
    }

    @Test
    void testSwitchLocale_updatesLocaleSuccessfully() {
        localizationModel.setLocale(Locale.forLanguageTag("it-CH"));
        localizationModel.init("i18n/messages", new Locale("it", "CH"));

        assertEquals("Ciao", localizationModel.localize("greeting"),
                "The key 'greeting' should return 'Ciao' in it_CH");
        assertEquals("Addio", localizationModel.localize("farewell"),
                "The key 'farewell' should return 'Addio' in it_CH");
    }


    @Test
    void testInitializationStatus_beforeAndAfterInit() {
        LocalizationModel uninitializedModel = new LocalizationModel();
        assertFalse(uninitializedModel.isInitialized(),
                "LocalizationModel should not be initialized before calling init");

        uninitializedModel.init("i18n/messages", Locale.US);
        assertTrue(uninitializedModel.isInitialized(),
                "LocalizationModel should be initialized after calling init");
    }

    @Test
    void testSupportedLocales() {
        assertTrue(localizationModel.getLocale().contains(Locale.forLanguageTag("it-CH")),
                "Supported locales should include 'it-CH'");
        assertTrue(localizationModel.getLocale().contains(Locale.forLanguageTag("en-US")),
                "Supported locales should include 'en-US'");
    }
}
