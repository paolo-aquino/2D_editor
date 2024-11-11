package ch.supsi.project.frontend.model;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;

import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;

public class LocalizationModel implements LocalizationHandler{

    private static LocalizationModel instance;

    private boolean initialized;

    private String bundleName;

    private ResourceBundle resourceBundle;

    private ObjectProperty<Locale> locale;

    protected LocalizationModel() {
        this.initialized = false;
    }

    public static LocalizationModel getInstance() {
        if (instance == null) {
            instance = new LocalizationModel();
        }
        return instance;
    }

    @Override
    public void init(String bundleName, Locale locale) {
        this.bundleName = bundleName;
        this.locale = new SimpleObjectProperty<>(locale);
        this.resourceBundle = ResourceBundle.getBundle(bundleName, locale);
        this.initialized = true;
    }

    @Override
    public String getBundleName() {
        return this.bundleName;
    }

    @Override
    public List<Locale> getLocale() {
        return List.of(
                Locale.forLanguageTag("it-CH"),
                Locale.forLanguageTag("en-US")
        );
    }

    @Override
    public void setLocale(Locale locale) {
        this.locale.set(locale);
    }

    @Override
    public ResourceBundle getResourceBundle() {
        return this.resourceBundle;
    }

    @Override
    public String localize(String key) {
        String translation;

        try {
            translation = resourceBundle.getString(key);
        } catch (MissingResourceException e) {
            translation = key;
        }

        return translation;
    }

    @Override
    public boolean isInitialized() {
        return this.initialized;
    }

}
