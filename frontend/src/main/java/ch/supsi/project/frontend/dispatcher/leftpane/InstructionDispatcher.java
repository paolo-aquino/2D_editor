package ch.supsi.project.frontend.dispatcher.leftpane;

import ch.supsi.project.frontend.command.AddButtonCommand;
import ch.supsi.project.frontend.controller.InstructionController;
import ch.supsi.project.frontend.controller.ListViewController;
import ch.supsi.project.frontend.dispatcher.DispatcherHandler;
import ch.supsi.project.frontend.model.ImageOperation;
import ch.supsi.project.frontend.observer.InstructionObserver;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;

import java.net.URL;
import java.util.ResourceBundle;

public class InstructionDispatcher implements DispatcherHandler, InstructionObserver {
    private final InstructionController controller;
    private AddButtonCommand addButtonCommand;

    @FXML private Label description;
    @FXML private VBox imageContainer;
    @FXML private ImageView image;
    @FXML private Button addButton;

    public InstructionDispatcher(InstructionController controller, ListViewController listViewController) {
        this.controller = controller;
        addButtonCommand = new AddButtonCommand(listViewController);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        controller.registerObserver(this);
        description.setText("Select a button to see its function");
        imageContainer.setVisible(false);

        addButton.setOnAction(e -> addButtonCommand.execute());
    }

    @Override
    public void update(String description, String imagePath, ImageOperation operation) {
        this.description.setText(description);
        image.setImage(new Image(imagePath));

        addButtonCommand.setImageOperation(operation);

        // Show the image container and the add button
        imageContainer.setVisible(true);
        addButton.setVisible(true);
    }
}