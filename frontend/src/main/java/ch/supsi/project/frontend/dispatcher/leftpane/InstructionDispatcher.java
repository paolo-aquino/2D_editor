package ch.supsi.project.frontend.dispatcher.leftpane;

import ch.supsi.project.frontend.command.AddButtonCommand;
import ch.supsi.project.frontend.controller.InstructionController;
import ch.supsi.project.frontend.controller.LocalizationController;
import ch.supsi.project.frontend.controller.PipelineListController;
import ch.supsi.project.frontend.controller.UIElementController;
import ch.supsi.project.frontend.dispatcher.DispatcherHandler;
import ch.supsi.project.frontend.model.EditorStatus;
import ch.supsi.project.frontend.model.ImageOperation;
import ch.supsi.project.frontend.observer.InstructionObserver;

import ch.supsi.project.frontend.observer.UIElementObserver;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;

import java.net.URL;
import java.util.ResourceBundle;

public class InstructionDispatcher implements DispatcherHandler, InstructionObserver, UIElementObserver {
    private final InstructionController controller;
    private final AddButtonCommand addButtonCommand;
    private final UIElementController uiElementController;
    private final LocalizationController localizationController;

    @FXML private Text description;
    @FXML private VBox imageContainer;
    @FXML private ImageView image;
    @FXML private Button addFunction;

    public InstructionDispatcher(InstructionController controller, PipelineListController pipelineListController, UIElementController uiElementController, LocalizationController localizationController) {
        this.controller = controller;
        addButtonCommand = new AddButtonCommand(pipelineListController);
        this.uiElementController = uiElementController;
        this.localizationController = localizationController;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        uiElementController.registerObserver(EditorStatus.IMAGE_LOADED,this);
        addFunction.setDisable(true);
        controller.registerObserver(this);

        description.setText(localizationController.localize("ui.instruction.information"));
        description.setTextAlignment(TextAlignment.CENTER);
        addFunction.setText(localizationController.localize("ui.instruction.button"));
        imageContainer.setVisible(false);

        addFunction.setOnAction(e -> addButtonCommand.execute());
    }

    @Override
    public void update(String description, String imagePath, ImageOperation operation) {
        this.description.setText(description);
        image.setImage(new Image(imagePath));

        addButtonCommand.setImageOperation(operation);

        //TODO da rivedere
        imageContainer.setVisible(true);
        addFunction.setVisible(true);
    }

    @Override
    public void updateDisable(boolean enable) {
        addFunction.setDisable(enable);
    }
}