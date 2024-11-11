package ch.supsi.project.frontend.controller;

import ch.supsi.project.frontend.model.LocalizationHandler;

import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

public class LocalizationController {

    private static LocalizationHandler localizationHandler;
    private static LocalizationController localizationController;

    private LocalizationController(LocalizationHandler localizationHandler) {
        LocalizationController.localizationHandler = localizationHandler;
    }

    public static LocalizationController createLocalizationController(LocalizationHandler localizationHandler) {
        if (localizationController == null) {
            localizationController = new LocalizationController(localizationHandler);
        }
        return localizationController;
    }

    public static LocalizationController getLocalizationController() {
        return localizationController;
    }

    public String getBundleName(){
        if (localizationHandler.isInitialized()){
            return localizationHandler.getBundleName();
        }

        return null;
    }

    public List<Locale> getLocale(){
        if (localizationHandler.isInitialized()){
            return localizationHandler.getLocale();
        }
        return null;
    }

    public void setLocale(Locale locale) {
        if (localizationHandler.isInitialized()) {
            localizationHandler.setLocale(locale);
        }
    }

    public ResourceBundle getBundle(){
        if (localizationHandler.isInitialized()){
            return localizationHandler.getResourceBundle();
        }

        return null;
    }

    public String localize(String key){
        if (key == null || key.isEmpty()){
            return "";
        }

        if (localizationHandler.isInitialized()){
            return localizationHandler.localize(key);
        }

        return key;
    }
}
