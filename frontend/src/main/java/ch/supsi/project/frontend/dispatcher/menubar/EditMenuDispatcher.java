package ch.supsi.project.frontend.dispatcher.menubar;

import ch.supsi.project.frontend.command.EditUndoCommand;
import ch.supsi.project.frontend.controller.ImageController;
import ch.supsi.project.frontend.controller.LocalizationController;
import ch.supsi.project.frontend.controller.LogListController;
import ch.supsi.project.frontend.controller.UIElementController;
import ch.supsi.project.frontend.dispatcher.DispatcherHandler;
import ch.supsi.project.frontend.model.EditorStatus;
import ch.supsi.project.frontend.model.ImageEditor;
import ch.supsi.project.frontend.observer.UIElementObserver;
import ch.supsi.project.frontend.preference.LocalePreferencesHandler;
import ch.supsi.project.frontend.preference.UserPreferences;
import javafx.fxml.FXML;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;

import java.net.URL;
import java.util.Objects;
import java.util.ResourceBundle;

public class EditMenuDispatcher implements DispatcherHandler, UIElementObserver {
    private final LocalePreferencesHandler localePreferencesHandler;
    private final EditUndoCommand editUndoCommand;
    private final UIElementController uiElementController;

    @FXML private MenuItem editUndo;
    @FXML private Menu editLanguage;

    public EditMenuDispatcher(final ImageEditor imageEditor, final ImageController imageController, final UserPreferences userPreferences, final UIElementController uiElementController, final LogListController logListController) {
        this.editUndoCommand = new EditUndoCommand(imageEditor, imageController, logListController);
        this.localePreferencesHandler = userPreferences;
        this.uiElementController = uiElementController;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        uiElementController.registerObserver(EditorStatus.IN_PROGRESS,this);
        editUndo.setOnAction(e -> editUndoCommand.execute());
        editUndo.setDisable(true);

        LocalizationController localizationController = LocalizationController.getLocalizationController();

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
        LocalizationController localizationController = LocalizationController.getLocalizationController();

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
    public void updateDisable(boolean enable) {
        editUndo.setDisable(enable);
    }
}