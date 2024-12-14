package ch.supsi.project.frontend.dispatcher.leftpane;

import ch.supsi.project.frontend.command.ButtonAddCommand;
import ch.supsi.project.frontend.composite.Component;
import ch.supsi.project.frontend.composite.ControlComponent;
import ch.supsi.project.frontend.dto.InstructionDTO;
import ch.supsi.project.frontend.controller.LocalizationController;
import ch.supsi.project.frontend.dispatcher.AbstractDispatcher;
import ch.supsi.project.frontend.model.ObservableHandler;
import ch.supsi.project.frontend.model.ProcessState;
import ch.supsi.project.frontend.observer.InstructionObserver;

import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;

import java.lang.reflect.Field;
import java.net.URL;
import java.util.ResourceBundle;

public class InstructionDispatcher extends AbstractDispatcher implements InstructionObserver, ControlComponent {
    private final ObservableHandler<InstructionObserver> instruction;

    private final ButtonAddCommand buttonAddCommand;
    private final LocalizationController localizationController;

    @FXML private Text description;
    @FXML private VBox imageContainer;
    @FXML private ImageView image;

    @FXML
    @Component(condition = ProcessState.LOADED)
    private Button addFunction;

    public InstructionDispatcher(ButtonAddCommand buttonAddCommand, ObservableHandler<InstructionObserver> instruction, LocalizationController localizationController) {
        this.instruction = instruction;
        this.buttonAddCommand = buttonAddCommand;
        this.localizationController = localizationController;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        instruction.registerObserver(this);

        addFunction.setDisable(true);

        description.setText(localizationController.localize("ui.instruction.information"));
        description.setTextAlignment(TextAlignment.CENTER);
        addFunction.setText(localizationController.localize("ui.instruction.button"));
        imageContainer.setVisible(false);

        addFunction.setOnAction(e -> buttonAddCommand.execute());
    }

    @Override
    public void update(InstructionDTO instruction) {
        this.description.setText(instruction.operation().getOperationDescription());
        image.setImage(new Image(instruction.imagePath()));

        buttonAddCommand.setImageOperation(instruction.operation());

        if(!imageContainer.isVisible()) {
            imageContainer.setVisible(true);
            addFunction.setVisible(true);
        }
    }

    @Override
    public void setEnable(ProcessState state) {
        updateComponentState(state, false);
    }

    @Override
    public void setDisable(ProcessState state) {
        updateComponentState(state, true);
    }

    private void updateComponentState(ProcessState state, boolean disable) {
        for (Field field : this.getClass().getDeclaredFields()) {
            if (field.isAnnotationPresent(Component.class)) {
                Component annotation = field.getAnnotation(Component.class);
                ProcessState condition = annotation.condition();

                if (condition != state)
                    continue;

                try {
                    field.setAccessible(true);
                    Node node = (Node) field.get(this);
                    node.setDisable(disable);
                } catch (IllegalAccessException ignored) {}
            }
        }
    }
}