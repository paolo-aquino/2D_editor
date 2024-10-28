package ch.supsi.project.frontend.dispatcher.leftpane;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;

import java.util.Objects;

public class DescriptionPaneDispatcher {
    @FXML private Label descriptionLabel;
    @FXML private HBox imageContainer;
    @FXML private ImageView image1;
    @FXML private ImageView image2;
    @FXML private Button addButton;

    public void initialize() {
        imageContainer.setVisible(false);
        addButton.setVisible(false);
    }

    public void updatePane(String description, String imagePath1, String imagePath2) {
        descriptionLabel.setText(description);

        // Load images
        Image img1 = new Image(Objects.requireNonNull(getClass().getResourceAsStream(imagePath1)));
        Image img2 = new Image(Objects.requireNonNull(getClass().getResourceAsStream(imagePath2)));

        image1.setImage(img1);
        image2.setImage(img2);

        // Show the image container and the add button
        imageContainer.setVisible(true);
        addButton.setVisible(true);
    }

}
