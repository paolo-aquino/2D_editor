package ch.supsi.project.backend.images;

import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.*;

public class FileSystemManager {

    private static FileSystemManager instance;
    private Stage primaryStage;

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
        String magicNumber = readMagicNumber(filePath);
        FileType fileType = FileType.fromMagicNumber(magicNumber);
        FileOperationStrategy strategy = fileType.getStrategy();
        return strategy.load(filePath);
    }

    public void saveImage(ImageFile image, String filePath) throws IOException {
        FileType fileType = idenitfyFileType(image);
        FileOperationStrategy strategy = fileType.getStrategy();
        strategy.save(image, filePath);
    }

    public String readMagicNumber(String filePath) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String magicNumber = reader.readLine();

            if (magicNumber == null) {
                throw new IOException("Empty file");
            }

            return magicNumber.trim();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public FileType idenitfyFileType(ImageFile image){
        if (image instanceof PBMImage) {
            return FileType.PBM;
        } else if (image instanceof  PGMImage) {
            return FileType.PGM;
        } else if (image instanceof PPMImage) {
            return FileType.PPM;
        } else {
            throw new IllegalArgumentException("Unsupported image type: " + image.getClass().getName());
        }
    }

    public File showSaveDialog(FileType fileType) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save Image");

        switch (fileType) {
            case PBM:
                fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PBM Images (*.pbm)", "*.pbm"));
                break;
            case PGM:
                fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PGM Images (*.pgm)", "*.pgm"));
                break;
            case PPM:
                fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PPM Images (*.ppm)", "*.ppm"));
                break;
        }

        return fileChooser.showSaveDialog(primaryStage);
    }

    public File showOpenDialog(FileType fileType) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Open Image");

        switch (fileType) {
            case PBM:
                fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PBM Images (*.pbm)", "*.pbm"));
                break;
            case PGM:
                fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PGM Images (*.pbm", "*.pgm"));
                break;
            case PPM:
                fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("PPM Images (*.ppm)", "*.ppm"));
                break;
        }

        return fileChooser.showOpenDialog(primaryStage);
    }
}
