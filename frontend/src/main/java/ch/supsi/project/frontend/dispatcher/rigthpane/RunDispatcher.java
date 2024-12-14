package ch.supsi.project.frontend.dispatcher.rigthpane;

import ch.supsi.project.frontend.command.RunButtonCommand;
import ch.supsi.project.frontend.composite.Component;
import ch.supsi.project.frontend.composite.ControlComponent;
import ch.supsi.project.frontend.dispatcher.AbstractDispatcher;
import ch.supsi.project.frontend.model.ProcessState;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

import java.lang.reflect.Field;
import java.net.URL;
import java.util.ResourceBundle;

public class RunDispatcher extends AbstractDispatcher implements ControlComponent {
    final private RunButtonCommand runButtonCommand;

    @FXML
    @Component(condition = ProcessState.IN_PROGRESS)
    private Button runButton;

    public RunDispatcher(final RunButtonCommand runButtonCommand) {
        this.runButtonCommand = runButtonCommand;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        runButton.setDisable(true);
        runButton.setText("Run");
        runButton.setOnAction(e -> runButtonCommand.execute());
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
                    Button button = (Button) field.get(this);
                    button.setDisable(disable);
                } catch (IllegalAccessException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}