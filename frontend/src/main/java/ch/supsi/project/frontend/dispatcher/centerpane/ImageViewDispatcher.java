package ch.supsi.project.frontend.dispatcher.centerpane;

import ch.supsi.project.backend.images.persistance.PPMFileStrategy;
import ch.supsi.project.backend.images.type.ImageFile;
import ch.supsi.project.frontend.controller.ImageController;
import ch.supsi.project.frontend.dispatcher.DispatcherHandler;
import ch.supsi.project.frontend.observer.ImageObserver;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class ImageViewDispatcher implements DispatcherHandler, ImageObserver {
    private final ImageController imageController;

    @FXML private Label message;
    @FXML private Canvas imageCanvas;

    public ImageViewDispatcher(ImageController imageController) {
        this.imageController = imageController;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        imageController.registerObserver(this);
        message.setText("Open an image to start");
    }

    @Override
    public void update(ImageFile imageFile) {
        message.setVisible(false);

        PPMFileStrategy a = PPMFileStrategy.getInstance();
        try {
            imageFile = a.convert(imageFile, "");
        } catch (IOException e) {

        }

        // Set canvas size to match the image dimensions
        imageCanvas.setWidth(imageFile.getWidth());
        imageCanvas.setHeight(imageFile.getHeight());

        GraphicsContext gc = imageCanvas.getGraphicsContext2D();

        // Clear the existing canvas
        gc.clearRect(0, 0, imageCanvas.getWidth(), imageCanvas.getHeight());

        // Draw each pixel from ImageFile onto the canvas
        for (int y = 0; y < imageFile.getHeight(); y++) {
            for (int x = 0; x < imageFile.getWidth(); x++) {
                int[] pixelValues = imageFile.getPixel(x, y);
                if (pixelValues.length >= 3) { // Ensure we have at least 3 values
                    Color color = getColorFromPixel(pixelValues, imageFile.getMaxColor());
                    gc.getPixelWriter().setColor(x, y, color);
                }
            }
        }

        imageCanvas.setVisible(true);
    }

    private Color getColorFromPixel(int[] pixelValues, int maxColor) {
        double red = (double) pixelValues[0] / maxColor;   // Ensure maxColor is 255 for typical RGB
        double green = (double) pixelValues[1] / maxColor;
        double blue = (double) pixelValues[2] / maxColor;

        // Clamp values to be in the range [0.0, 1.0]
        red = Math.min(1.0, Math.max(0.0, red));
        green = Math.min(1.0, Math.max(0.0, green));
        blue = Math.min(1.0, Math.max(0.0, blue));

        return new Color(red, green, blue, 1.0);
    }
}