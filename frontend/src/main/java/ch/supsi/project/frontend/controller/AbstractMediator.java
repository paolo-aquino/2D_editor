package ch.supsi.project.frontend.controller;

import javafx.stage.Stage;

public class AbstractMediator {
    protected Stage parentStage;
    protected LocalizationController localizationController;

    public AbstractMediator() {
        localizationController = LocalizationController.getInstance();
    }

    public void setParentStage(Stage parentStage) {
        this.parentStage = parentStage;
    }
}