package ch.supsi.project.backend.images;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class FileSystemManager {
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
        if (image instanceof PPMImage) {
            return FileType.PBM;
        } else if (image instanceof  PGMImage) {
            return FileType.PGM;
        } else if (image instanceof PPMImage) {
            return FileType.PPM;
        } else {
            throw new IllegalArgumentException("Unsupported image type: " + image.getClass().getName());
        }
    }
}
