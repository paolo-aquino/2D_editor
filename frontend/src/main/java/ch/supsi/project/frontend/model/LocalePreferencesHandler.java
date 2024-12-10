package ch.supsi.project.frontend.model;

import java.util.Locale;

public interface LocalePreferencesHandler {
    Locale getLocale();
    void setLocale(Locale locale);
}
