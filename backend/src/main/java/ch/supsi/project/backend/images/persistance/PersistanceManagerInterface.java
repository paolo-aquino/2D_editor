package ch.supsi.project.backend.images.persistance;

import ch.supsi.project.backend.images.type.ImageFile;
import java.io.IOException;

public interface PersistanceManagerInterface {
    public ImageFile loadImage(String filePath) throws IOException;
    public void saveImage(ImageFile image, String filePath) throws IOException;
    public void saveImageAs(ImageFile imageFile, String filePath) throws IOException;
}
