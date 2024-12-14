package ch.supsi.project.frontend.dispatcher.menubar;

import ch.supsi.project.frontend.command.EditUndoCommand;
import ch.supsi.project.frontend.composite.Component;
import ch.supsi.project.frontend.composite.ControlComponent;
import ch.supsi.project.frontend.controller.LocalizationController;
import ch.supsi.project.frontend.model.LocalePreferencesHandler;
import ch.supsi.project.frontend.model.ProcessState;
import ch.supsi.project.frontend.model.UserPreferences;
import javafx.fxml.FXML;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;

import java.net.URL;
import java.util.Objects;
import java.util.ResourceBundle;

public class EditMenuDispatcher extends AbstractMenuDispatcher implements ControlComponent {
    private final EditUndoCommand editUndoCommand;

    private final LocalePreferencesHandler localePreferencesHandler;
    private final LocalizationController localizationController;

    @FXML
    @Component(condition = ProcessState.MODIFIED)
    private MenuItem editUndo;

    @FXML private Menu editLanguage;

    public EditMenuDispatcher(final EditUndoCommand editUndoCommand, final UserPreferences userPreferences, final LocalizationController localizationController) {
        super();
        this.editUndoCommand = editUndoCommand;
        this.localePreferencesHandler = userPreferences;
        this.localizationController = localizationController;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {


        editUndo.setOnAction(e -> editUndoCommand.execute());
        editUndo.setDisable(true);

        editUndo.setText(localizationController.localize("ui.edit.undo"));
        editLanguage.setText(localizationController.localize("ui.edit.language"));

        buildLanguageMenu();

        // CTRL + Z on Windows, CMD + Z on macOS
        editUndo.setAccelerator(new KeyCodeCombination(
                KeyCode.Z,
                KeyCombination.SHORTCUT_DOWN
        ));
    }

    private void buildLanguageMenu() {
        Objects.requireNonNull(localizationController.getLocale()).forEach((locale) -> {
            MenuItem languages = new MenuItem(locale.getDisplayLanguage(locale));
            languages.setOnAction((event) -> {
                localizationController.setLocale(locale);
                localePreferencesHandler.setLocale(locale);
            });
            editLanguage.getItems().add(languages);
        });
    }

    @Override
    public void setEnable(ProcessState state) {
        updateComponentState(state, false);
    }

    @Override
    public void setDisable(ProcessState state) {
        updateComponentState(state, true);
    }
}