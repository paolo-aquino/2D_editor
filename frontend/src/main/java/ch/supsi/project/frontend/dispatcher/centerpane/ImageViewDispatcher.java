package ch.supsi.project.frontend.dispatcher.centerpane;

import ch.supsi.project.frontend.dispatcher.DispatcherHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;

import java.net.URL;
import java.util.ResourceBundle;

public class ImageViewDispatcher implements DispatcherHandler {
    @FXML private Label message;
    @FXML private ImageView imageView;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }
}