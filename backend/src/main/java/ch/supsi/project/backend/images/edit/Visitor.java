package ch.supsi.project.backend.images.edit;

import ch.supsi.project.backend.images.PBMImage;
import ch.supsi.project.backend.images.PGMImage;
import ch.supsi.project.backend.images.PPMImage;

public interface Visitor {
    void visit(PBMImage pbmImage);
    void visit(PGMImage pgmImage);
    void visit(PPMImage ppmImage);
}
