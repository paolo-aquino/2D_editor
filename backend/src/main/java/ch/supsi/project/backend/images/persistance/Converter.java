package ch.supsi.project.backend.images.persistance;

import ch.supsi.project.backend.images.type.ImageFile;
import ch.supsi.project.backend.images.type.PBMImage;
import ch.supsi.project.backend.images.type.PGMImage;
import ch.supsi.project.backend.images.type.PPMImage;

public interface Converter<T extends ImageFile> {
    T convert(PPMImage ppmImage);
    T convert(PGMImage pgmImage);
    T convert(PBMImage pbmImage);
}
