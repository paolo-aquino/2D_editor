package ch.supsi.project.frontend.controller;

import javafx.scene.control.Alert;

public class AbstractMediator {
    protected Alert alert;

    public AbstractMediator() {}

    public Alert getAlert() {
        return alert;
    }

    public void setAlert(Alert alert) {
        this.alert = alert;
    }
}