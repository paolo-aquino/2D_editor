package ch.supsi.project.frontend.controller;

import ch.supsi.project.frontend.model.LocalizationHandler;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class LocalizationControllerTest {

    private LocalizationController localizationController;

    @BeforeEach
    public void setUp() {
        localizationController = LocalizationController.getInstance();
    }

    @Test
    public void testGetInstance() {
        LocalizationController anotherInstance = LocalizationController.getInstance();
        Assertions.assertNotNull(anotherInstance);
        Assertions.assertEquals(localizationController, anotherInstance);
    }

    @Test
    public void testInitAndLocalization() {
        LocalizationHandler mockHandler = Mockito.mock(LocalizationHandler.class);
        Mockito.when(mockHandler.isInitialized()).thenReturn(true);
        Mockito.when(mockHandler.localize("key.valid")).thenReturn("Localized Value");

        localizationController.init(mockHandler);

        String result = localizationController.localize("key.valid");
        Assertions.assertEquals("Localized Value", result);
    }

    @Test
    public void testInitNotCalled() {
        LocalizationController uninitializedController = new LocalizationController();

        IllegalStateException exception = Assertions.assertThrows(IllegalStateException.class, () -> {
            uninitializedController.localize("key.invalid");
        });

        Assertions.assertEquals("The localization controller has not been initialized.", exception.getMessage());
    }

    @Test
    public void testNullKey() {
        LocalizationHandler mockHandler = Mockito.mock(LocalizationHandler.class);
        Mockito.when(mockHandler.isInitialized()).thenReturn(true);

        localizationController.init(mockHandler);

        String result = localizationController.localize(null);
        Assertions.assertEquals("", result);
    }

    @Test
    public void testEmptyKey() {
        LocalizationHandler mockHandler = Mockito.mock(LocalizationHandler.class);
        Mockito.when(mockHandler.isInitialized()).thenReturn(true);

        localizationController.init(mockHandler);

        String result = localizationController.localize("");
        Assertions.assertEquals("", result);
    }

    @Test
    public void testSetAndGetLocale() {
        LocalizationHandler mockHandler = Mockito.mock(LocalizationHandler.class);
        Locale testLocale = Locale.ENGLISH;
        Mockito.when(mockHandler.isInitialized()).thenReturn(true);
        Mockito.when(mockHandler.getLocale()).thenReturn(Collections.singletonList(testLocale));

        localizationController.init(mockHandler);

        localizationController.setLocale(testLocale);
        Mockito.verify(mockHandler, Mockito.times(1)).setLocale(testLocale);

        List<Locale> locales = localizationController.getLocale();
        Assertions.assertNotNull(locales);
        Assertions.assertEquals(1, locales.size());
        Assertions.assertEquals(testLocale, locales.get(0));
    }

    @Test
    public void testGetLocaleWhenNotInitialized() {
        LocalizationHandler mockHandler = Mockito.mock(LocalizationHandler.class);
        Mockito.when(mockHandler.isInitialized()).thenReturn(false);

        localizationController.init(mockHandler);

        List<Locale> locales = localizationController.getLocale();
        Assertions.assertNull(locales);
    }

    @Test
    public void testLocalizeWhenHandlerNotInitialized() {
        LocalizationHandler mockHandler = Mockito.mock(LocalizationHandler.class);
        Mockito.when(mockHandler.isInitialized()).thenReturn(false);

        localizationController.init(mockHandler);

        String result = localizationController.localize("key.fallback");
        Assertions.assertEquals("key.fallback", result);
    }
}