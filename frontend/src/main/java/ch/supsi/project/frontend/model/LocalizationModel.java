package ch.supsi.project.frontend.model;

import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;

public class LocalizationModel implements LocalizationHandler{

    private static LocalizationModel instance;

    private String bundleName;

    private Locale locale;

    private ResourceBundle resourceBundle;

    protected LocalizationModel() {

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
        this.locale = locale;
        this.resourceBundle = ResourceBundle.getBundle(bundleName, locale);
    }

    @Override
    public String getBundleName() {
        return this.bundleName;
    }

    @Override
    public Locale getLocale() {
        return this.locale;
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

}
