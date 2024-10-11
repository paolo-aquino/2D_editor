package ch.supsi.project.backend.images;

import java.io.IOException;

public interface FileOperationStrategy {
    ImageFile load(String filePath) throws IOException;
    void save(ImageFile image, String filePath) throws IOException;
}
