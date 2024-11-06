package ch.supsi.project.frontend.controller;

import ch.supsi.project.frontend.model.LocalizationHandler;

import java.util.Locale;
import java.util.ResourceBundle;

public class LocalizationController {

    private static LocalizationController instance;
    private LocalizationHandler localizationHandler;
    private boolean initialized = false;

    private LocalizationController() {
    }

    public static LocalizationController getInstance() {
        if (instance == null) {
            instance = new LocalizationController();
        }
        return instance;
    }

    public void init(LocalizationHandler localizationHandler) {
        this.localizationHandler = localizationHandler;
        initialized = true;
    }

    public String localize(String key){
        if (!initialized) {
            throw new IllegalStateException("The localization controller has not been initialized.");
        }


        if (key == null || key.isEmpty()){
            return "";
        }

        if (localizationHandler.isInitialized()){
            return localizationHandler.localize(key);
        }

        return key;
    }
}
