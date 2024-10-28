package preference;

import ch.supsi.project.frontend.preference.UserPreferences;

import java.nio.file.Path;
import java.util.Locale;

public class PreferenceTest {
    /*
    @Override
    public Locale getLocale() {
        String language = properties.getProperty("language");

        Locale fallBack = Locale.US;

        return language == null ? fallBack : Locale.forLanguageTag(language);
    }

    @Override
    public void setLocale(Locale locale) {
        properties.setProperty("language", locale.toLanguageTag());
        savePreferences();
    }
    @Override
    public Path getUserPreferencesDirectoryPath() {
        return Path.of(userHomeDirectory, preferencesDirectory);
    }
    */

    /**
    @Test
    public void testGetLocal(){
        UserPreferences userPreferences= UserPreferences.getInstance();
        Locale local=userPreferences.getLocale();
        Local expected =  Locale.forLanguageTag(properties.getProperty("language");


    }
    */




}
