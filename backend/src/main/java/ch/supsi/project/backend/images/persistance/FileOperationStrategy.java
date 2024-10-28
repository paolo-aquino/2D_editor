package ch.supsi.project.backend.images.persistance;

import ch.supsi.project.backend.images.type.ImageFile;
import ch.supsi.project.backend.images.type.ImageType;

import java.io.IOException;

public interface FileOperationStrategy {
    final static float REDVALUE = 0.299f;
    final static float GREENVALUE = 0.587f;
    final static float BLUEVALUE = 0.114f;
    final static int THRESHOLD = 128;
    ImageFile load(String filePath) throws IOException;
    void save(ImageFile image, String filePath) throws IOException;
    void convertAndSave(ImageFile image, String filePath) throws IOException;
}
