package ch.supsi.project.frontend.dispatcher.menubar;

import ch.supsi.project.frontend.command.ShowAboutCommand;
import ch.supsi.project.frontend.controller.LocalizationController;
import ch.supsi.project.frontend.dispatcher.DispatcherHandler;
import javafx.fxml.FXML;
import javafx.scene.control.MenuItem;
import javafx.scene.input.KeyCodeCombination;

import java.net.URL;
import java.util.ResourceBundle;

public class HelpMenuDispatcher implements DispatcherHandler {
    private final ShowAboutCommand showAboutMenuCommand;
    private final LocalizationController localizationController;

    @FXML
    private MenuItem helpAbout;

    public HelpMenuDispatcher(LocalizationController localizationController) {
        this.showAboutMenuCommand = new ShowAboutCommand(localizationController);
        this.localizationController = localizationController;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        helpAbout.setOnAction(e -> showAboutMenuCommand.execute());
        helpAbout.setText(localizationController.localize("ui.help.about"));
        helpAbout.setAccelerator(new KeyCodeCombination(javafx.scene.input.KeyCode.F1));
    }
}