package ch.supsi.project.backend.images.edit;

import ch.supsi.project.backend.images.ImageFile;
import ch.supsi.project.backend.images.PBMImage;
import ch.supsi.project.backend.images.PGMImage;
import ch.supsi.project.backend.images.PPMImage;

public class VisitorNegative implements Visitor{
    private static VisitorNegative instance;

    private VisitorNegative() {
    }
    public static VisitorNegative getInstance() {
        if (instance == null) {
            instance = new VisitorNegative();
        }
        return instance;
    }

    @Override
    public void visit(PBMImage image) {
        int width = image.getWidth();
        int height = image.getHeight();
        for (int y = 0; y < height; ++y) {
            for (int x = 0; x < width; ++x) {
                int[] negativeValue=new int[1];
                if(image.getPixel(x, y)[0]<=0){
                    negativeValue[0]=1;
                }else {
                    negativeValue[0]=0;
                }
                image.setPixel(x,y, negativeValue);
            }
        }
    }

    @Override
    public void visit(PGMImage image) {
        int width = image.getWidth();
        int height = image.getHeight();
        for (int y = 0; y < height; ++y) {
            for (int x = 0; x < width; ++x) {
                int[] negativeValue=new int[1];
                negativeValue[0]=255-image.getPixel(x,y)[0];
                image.setPixel(x,y, negativeValue);
            }
        }
    }

    @Override
    public void visit(PPMImage image) {
        int width = image.getWidth();
        int height = image.getHeight();
        for (int y = 0; y < height; ++y) {
            for (int x = 0; x < width; ++x) {
                int[] negativeValue=new int[3];
                negativeValue[0]=255-image.getPixel(x,y)[0];
                negativeValue[1]=255-image.getPixel(x,y)[1];
                negativeValue[2]=255-image.getPixel(x,y)[2];
                image.setPixel(x,y, negativeValue);
            }
        }
    }

}
