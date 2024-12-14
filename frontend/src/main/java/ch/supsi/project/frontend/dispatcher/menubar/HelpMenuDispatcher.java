package ch.supsi.project.frontend.dispatcher.menubar;

import ch.supsi.project.frontend.command.AboutCommand;
import ch.supsi.project.frontend.controller.LocalizationController;
import ch.supsi.project.frontend.dispatcher.AbstractDispatcher;
import javafx.fxml.FXML;
import javafx.scene.control.MenuItem;
import javafx.scene.input.KeyCodeCombination;

import java.net.URL;
import java.util.ResourceBundle;

public class HelpMenuDispatcher extends AbstractDispatcher {
    private final AboutCommand aboutCommand;
    private final LocalizationController localizationController;

    @FXML
    private MenuItem helpAbout;

    public HelpMenuDispatcher(AboutCommand aboutCommand, LocalizationController localizationController) {
        this.aboutCommand = aboutCommand;
        this.localizationController = localizationController;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        helpAbout.setOnAction(e -> aboutCommand.execute());
        helpAbout.setText(localizationController.localize("ui.help.about"));
        helpAbout.setAccelerator(new KeyCodeCombination(javafx.scene.input.KeyCode.F1));
    }
}