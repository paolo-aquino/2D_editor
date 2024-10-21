package ch.supsi.project.backend.images.edit;

import ch.supsi.project.backend.images.type.PBMImage;
import ch.supsi.project.backend.images.type.PGMImage;
import ch.supsi.project.backend.images.type.PPMImage;

public interface Visitor {
    void visit(PBMImage pbmImage);
    void visit(PGMImage pgmImage);
    void visit(PPMImage ppmImage);
}
