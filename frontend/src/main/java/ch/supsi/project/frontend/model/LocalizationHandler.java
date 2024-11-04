package ch.supsi.project.frontend.model;

import java.util.Locale;
import java.util.ResourceBundle;

public interface LocalizationHandler{
    void init(String bundleName, Locale locale);
    String getBundleName();
    Locale getLocale();
    ResourceBundle getResourceBundle();
    String localize(String key);
    boolean isInitialized();
}
