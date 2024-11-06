package ch.supsi.project.frontend.controller;

import ch.supsi.project.frontend.model.LocalizationHandler;

import java.util.Locale;
import java.util.ResourceBundle;

public class LocalizationController {

    private LocalizationHandler localizationHandler;

    public LocalizationController(LocalizationHandler localizationHandler) {
        this.localizationHandler = localizationHandler;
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
