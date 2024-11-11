package ch.supsi.project.frontend.dispatcher.centerpane;

import ch.supsi.project.backend.images.type.ImageFile;
import ch.supsi.project.frontend.controller.ImageController;
import ch.supsi.project.frontend.controller.ImageVisibleController;
import ch.supsi.project.frontend.controller.LocalizationController;
import ch.supsi.project.frontend.dispatcher.DispatcherHandler;
import ch.supsi.project.frontend.observer.ImageObserver;
import ch.supsi.project.frontend.observer.ImageVisibleObserver;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;
import javafx.scene.paint.Color;

import java.net.URL;
import java.util.ResourceBundle;

public class ImageViewDispatcher implements DispatcherHandler, ImageObserver, ImageVisibleObserver {
    private final ImageController imageController;
    private final ImageVisibleController imageVisibleController;
    private final LocalizationController localizationController;

    @FXML private Label message;
    @FXML private Canvas imageCanvas;

    public ImageViewDispatcher(ImageController imageController, ImageVisibleController imageVisibleController, LocalizationController localizationController) {
        this.imageController = imageController;
        this.imageVisibleController = imageVisibleController;
        this.localizationController = localizationController;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        imageController.registerObserver(this);
        imageVisibleController.registerObserver(this);
        message.setText(localizationController.localize("ui.image.message"));
    }

    @Override
    public void update(ImageFile imageFile) {
        message.setVisible(false);

        // Clear the existing canvas
        GraphicsContext gc = imageCanvas.getGraphicsContext2D();
        gc.clearRect(0, 0, imageCanvas.getWidth(), imageCanvas.getHeight());

        // Calculate scale to ensure the image fits within the canvas
        double scale = getScale(imageFile);

        // Calculate scaled width and height
        double scaledWidth = imageFile.getWidth() * scale;
        double scaledHeight = imageFile.getHeight() * scale;

        // Ensure the canvas size is big enough to show the image at the scaled size
        if (scaledWidth > imageCanvas.getWidth() || scaledHeight > imageCanvas.getHeight()) {
            imageCanvas.setWidth(scaledWidth);
            imageCanvas.setHeight(scaledHeight);
        }

        // Create a WritableImage to hold the scaled image
        WritableImage writableImage = new WritableImage(imageFile.getWidth(), imageFile.getHeight());
        PixelWriter pixelWriter = writableImage.getPixelWriter();

        // Write pixel colors to the WritableImage
        for (int y = 0; y < imageFile.getHeight(); y++) {
            for (int x = 0; x < imageFile.getWidth(); x++) {
                double red = imageFile.getRedForPixel(x, y);
                double green = imageFile.getGreenForPixel(x, y);
                double blue = imageFile.getBlueForPixel(x, y);
                double alpha = imageFile.getAlphaForPixel(x, y);

                Color color = new Color(red, green, blue, alpha);
                pixelWriter.setColor(x, y, color);
            }
        }

        // Calculate the position to center the image on the canvas
        double offsetX = (imageCanvas.getWidth() - scaledWidth) / 2;
        double offsetY = (imageCanvas.getHeight() - scaledHeight) / 2;

        // Draw the image onto the canvas
        gc.drawImage(writableImage, offsetX, offsetY, scaledWidth, scaledHeight);

        // Make the canvas visible
        imageCanvas.setVisible(true);
    }

    private double getScale(ImageFile imageFile) {
        double canvasMaxWidth = imageCanvas.getParent().getBoundsInLocal().getWidth();
        double canvasMaxHeight = imageCanvas.getParent().getBoundsInLocal().getHeight();

        // Avoid division by zero
        if (imageFile.getWidth() == 0 || imageFile.getHeight() == 0) {
            return 0;
        }

        // Calculate scale based on the canvas size to ensure image fits without clipping
        double scaleX = canvasMaxWidth / imageFile.getWidth();
        double scaleY = canvasMaxHeight / imageFile.getHeight();

        // Choose the smaller scale to prevent image clipping
        return Math.min(scaleX, scaleY);
    }


    @Override
    public void updateVisible(boolean isMessageVisible, boolean isImageVisible) {
        message.setVisible(isMessageVisible);
        imageCanvas.setVisible(isImageVisible);
    }
}