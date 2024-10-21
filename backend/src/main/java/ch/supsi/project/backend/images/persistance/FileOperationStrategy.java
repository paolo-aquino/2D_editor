package ch.supsi.project.backend.images.persistance;

import ch.supsi.project.backend.images.type.ImageFile;

import java.io.IOException;

public interface FileOperationStrategy {
    ImageFile load(String filePath) throws IOException;
    void save(ImageFile image, String filePath) throws IOException;
}
