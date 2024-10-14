package ch.supsi.project.backend.images;

import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.*;

public class FileSystemManager {

    private static FileSystemManager instance;
    private final Stage primaryStage;

    private FileSystemManager(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    public static FileSystemManager getInstance(Stage primaryStage) {
        if (instance == null) {
            instance = new FileSystemManager(primaryStage);
        }
        return instance;
    }

    public ImageFile loadImage(String filePath) throws IOException {
        return FileType.loadImage(filePath);
    }

    public void saveImage(ImageFile image, String filePath) throws IOException {
        FileType.saveImage(image, filePath);
    }

    @Deprecated
    public File showSaveDialog(FileType fileType) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save Image");

        switch (fileType) {
            case PBM ->{
                fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PBM Images (*.pbm)", "*.pbm"));
            }
            case PGM ->{
                fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PGM Images (*.pgm)", "*.pgm"));
            }
            case PPM ->{
                fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PPM Images (*.ppm)", "*.ppm"));
            }
        }

        return fileChooser.showSaveDialog(primaryStage);
    }

    @Deprecated
    public File showOpenDialog(FileType fileType) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Open Image");

        switch (fileType) {
            case PBM:
                fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PBM Images (*.pbm)", "*.pbm"));
                break;
            case PGM:
                fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PGM Images (*.pgm", "*.pgm"));
                break;
            case PPM:
                fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PPM Images (*.ppm)", "*.ppm"));
                break;
        }

        return fileChooser.showOpenDialog(primaryStage);
    }
}
