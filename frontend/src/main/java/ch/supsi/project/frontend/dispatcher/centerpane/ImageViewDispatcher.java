package ch.supsi.project.frontend.dispatcher.centerpane;

import ch.supsi.project.backend.images.type.ImageFile;
import ch.supsi.project.frontend.controller.LocalizationController;
import ch.supsi.project.frontend.dispatcher.AbstractDispatcher;
import ch.supsi.project.frontend.model.ObservableHandler;
import ch.supsi.project.frontend.observer.ImageObserver;
import javafx.fxml.FXML;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;
import javafx.scene.paint.Color;

import java.net.URL;
import java.util.ResourceBundle;

public class ImageViewDispatcher extends AbstractDispatcher implements ImageObserver {
    private final ObservableHandler<ImageObserver> image;
    private final LocalizationController localizationController;

    @FXML private Label message;
    @FXML private Canvas imageCanvas;

    public ImageViewDispatcher(ObservableHandler<ImageObserver> image, LocalizationController localizationController) {
        this.image = image;
        this.localizationController = localizationController;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        image.registerObserver(this);

        message.setText(localizationController.localize("ui.image.message"));

        imageCanvas.setVisible(false);
        message.setVisible(true);
    }

    @Override
    public void update(ImageFile imageFile) {
        if(imageFile == null) {
            GraphicsContext gc = imageCanvas.getGraphicsContext2D();
            gc.clearRect(0, 0, imageCanvas.getWidth(), imageCanvas.getHeight());
            imageCanvas.setVisible(false);
            message.setVisible(true);
            return;
        }

        if(message.isVisible())
            message.setVisible(false);

        GraphicsContext gc = imageCanvas.getGraphicsContext2D();
        gc.clearRect(0, 0, imageCanvas.getWidth(), imageCanvas.getHeight());

        // Calculate scale to ensure the image fits within the canvas
        double scale = getScale(imageFile);

        // Calculate scaled width and height
        double scaledWidth = imageFile.getWidth() * scale;
        double scaledHeight = imageFile.getHeight() * scale;

        if (scaledWidth > imageCanvas.getWidth() || scaledHeight > imageCanvas.getHeight()) {
            imageCanvas.setWidth(scaledWidth);
            imageCanvas.setHeight(scaledHeight);
        }

        // Create a WritableImage to hold the scaled image
        WritableImage writableImage = new WritableImage(imageFile.getWidth(), imageFile.getHeight());
        PixelWriter pixelWriter = writableImage.getPixelWriter();

        for (int y = 0; y < imageFile.getHeight(); y++) {
            for (int x = 0; x < imageFile.getWidth(); x++) {

                double red = imageFile.getColorForPixel(x, y).getRed() / 255.0;
                double green = imageFile.getColorForPixel(x, y).getGreen() / 255.0;
                double blue = imageFile.getColorForPixel(x, y).getBlue() / 255.0;
                double alpha = imageFile.getColorForPixel(x, y).getAlpha() / 255.0;

                Color color = new Color(red, green, blue, alpha);
                pixelWriter.setColor(x, y, color);
            }
        }

        double offsetX = (imageCanvas.getWidth() - scaledWidth) / 2;
        double offsetY = (imageCanvas.getHeight() - scaledHeight) / 2;

        gc.drawImage(writableImage, offsetX, offsetY, scaledWidth, scaledHeight);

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
}