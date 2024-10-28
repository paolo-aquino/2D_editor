package ch.supsi.project.frontend.preference;

import java.util.Locale;

public interface LocalePreferencesHandler {
    Locale getLocale();
    void setLocale(Locale locale);
}
