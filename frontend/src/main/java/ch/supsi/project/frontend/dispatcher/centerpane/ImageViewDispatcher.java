package ch.supsi.project.frontend.dispatcher.centerpane;

import ch.supsi.project.frontend.controller.ImageController;
import ch.supsi.project.frontend.dispatcher.DispatcherHandler;
import ch.supsi.project.frontend.observer.ImageObserver;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.image.WritableImage;

import java.net.URL;
import java.util.ResourceBundle;

public class ImageViewDispatcher implements DispatcherHandler, ImageObserver {
    private final ImageController imageController;

    @FXML private Label message;
    @FXML private ImageView imageView;

    public ImageViewDispatcher(ImageController imageController) {
        this.imageController = imageController;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        imageController.registerObserver(this);
        message.setText("Open an image to start");
    }

    @Override
    public void update(WritableImage image) {
        message.setVisible(false);
        imageView.setImage(image);
        imageView.setVisible(true);
    }
}