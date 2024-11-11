package ch.supsi.project.frontend.model;

import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

public interface LocalizationHandler extends Handler {
    void init(String bundleName, Locale locale);
    String getBundleName();
    List<Locale> getLocale();
    void setLocale(Locale locale);
    ResourceBundle getResourceBundle();
    String localize(String key);
}