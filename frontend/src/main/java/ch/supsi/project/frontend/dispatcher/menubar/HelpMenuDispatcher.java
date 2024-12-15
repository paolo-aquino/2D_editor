package ch.supsi.project.frontend.dispatcher.menubar;

import ch.supsi.project.frontend.command.AboutCommand;
import ch.supsi.project.frontend.command.HelpCommand;
import ch.supsi.project.frontend.controller.LocalizationController;
import ch.supsi.project.frontend.dispatcher.AbstractDispatcher;
import javafx.fxml.FXML;
import javafx.scene.control.MenuItem;
import javafx.scene.input.KeyCodeCombination;

import java.net.URL;
import java.util.ResourceBundle;

public class HelpMenuDispatcher extends AbstractDispatcher {
    private final AboutCommand aboutCommand;
    private final HelpCommand helpCommand;
    private final LocalizationController localizationController;

    @FXML private MenuItem helpAbout;
    @FXML private MenuItem helpHelp;

    public HelpMenuDispatcher(AboutCommand aboutCommand, HelpCommand helpCommand, LocalizationController localizationController) {
        this.helpCommand = helpCommand;
        this.aboutCommand = aboutCommand;
        this.localizationController = localizationController;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        helpHelp.setOnAction(e -> helpCommand.execute());
        helpAbout.setOnAction(e -> aboutCommand.execute());

        helpHelp.setText("Aiuto");
        helpHelp.setAccelerator(new KeyCodeCombination(javafx.scene.input.KeyCode.F1));

        helpAbout.setText(localizationController.localize("ui.help.about"));
    }
}