package ch.supsi.project.frontend.model;

import java.util.List;
import java.util.Locale;

public interface LocalizationHandler{
    void init(String bundleName, Locale locale);
    List<Locale> getLocale();
    void setLocale(Locale locale);
    String localize(String key);
    boolean isInitialized();
}
