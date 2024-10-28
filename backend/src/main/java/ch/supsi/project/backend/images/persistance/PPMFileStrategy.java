package ch.supsi.project.backend.images.persistance;

import ch.supsi.project.backend.images.type.*;

import java.io.*;

public class PPMFileStrategy implements FileOperationStrategy, Converter<PPMImage>{
    private final static int MAX_VALUE = 255;

    private static PPMFileStrategy instance;

    private PPMFileStrategy() {
    }

    public static PPMFileStrategy getInstance() {
        if (instance == null) {
            instance = new PPMFileStrategy();
        }
        return instance;
    }

    @Override
    public ImageFile load(String filePath) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String magicNumber = reader.readLine();
            if (!magicNumber.equals(ImageType.PPM.getMagicNumber())) {
                throw new IOException(String.format("Invalid PPM file format"));
            }

            String line;
            do {
                line = reader.readLine().trim();
            }while (line.startsWith("#") || line.isEmpty());

            String[] dimensions = line.split("\\s+");
            int width = Integer.parseInt(dimensions[0]);
            int height = Integer.parseInt(dimensions[1]);

            do {
                line = reader.readLine().trim();
            }while (line.startsWith("#") || line.isEmpty());

            int maxColor = Integer.parseInt(line);
            if (maxColor != 255){
                throw new IOException("Invalid max color format");
            }

            PPMImage ppmImage = new PPMImage(ImageType.fromMagicNumber(magicNumber), filePath, width, height);

            for (int y = 0; y < height; y++) {
                line = reader.readLine();
                if (line == null) {
                    throw new IOException("Invalid ppm file format");
                }
                String[] pixelValues = line.trim().split("\\s+");
                for (int x = 0; x < width; x++) {
                    int r = Integer.parseInt(pixelValues[x * 3]);
                    int g = Integer.parseInt(pixelValues[x * 3 + 1]);
                    int b = Integer.parseInt(pixelValues[x * 3 + 2]);
                    ppmImage.setPixel(x,y,new int[]{r,g,b});
                }
            }

            return ppmImage;
        }
    }

    @Override
    public void save(ImageFile image, String filePath) throws IOException {
        if (!(image instanceof PPMImage)) {
            throw new IllegalArgumentException("File invalid for PPM");
        }

        PPMImage ppmImage = (PPMImage) image;
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write(ImageType.PPM.getMagicNumber() + "\n");
            writer.write(ppmImage.getWidth() + " " + ppmImage.getHeight() + "\n");
            writer.write(MAX_VALUE + "\n");

            for (int y = 0; y < ppmImage.getHeight(); y++) {
                StringBuilder line = new StringBuilder();
                for (int x = 0; x < ppmImage.getWidth(); x++) {
                    int[] rgb = ppmImage.getPixel(x, y);
                    line.append(rgb[0]).append(" ").append(rgb[1]).append(" ").append(rgb[2]).append(" ");
                }
                writer.write(line.toString().trim() + "\n");
            }
        }
    }

    @Override
    public ImageFile convert(ImageFile image, String filePath) throws IOException {
        return image.accept(this);
    }

    @Override
    public PPMImage convert(PPMImage ppmImage) {
        return ppmImage;
    }

    @Override
    public PPMImage convert(PGMImage pgmImage) {
        int width = pgmImage.getWidth();
        int height = pgmImage.getHeight();
        PPMImage ppmImage = new PPMImage(ImageType.PPM, pgmImage.getFileName(), width, height);

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int grayScale = pgmImage.getPixel(x,y)[0];
                ppmImage.setPixel(x, y, new int[]{grayScale, grayScale, grayScale});
            }
        }
        return ppmImage;
    }

    @Override
    public PPMImage convert(PBMImage pbmImage) {
        int width = pbmImage.getWidth();
        int height = pbmImage.getHeight();
        PPMImage ppmImage = new PPMImage(ImageType.PPM, pbmImage.getFileName(), width, height);

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int binaryValue = pbmImage.getPixel(x,y)[0];
                int rgbValue = binaryValue == 1 ? MAX_VALUE : 0;
                ppmImage.setPixel(x, y, new int[]{rgbValue, rgbValue, rgbValue});
            }
        }
        return ppmImage;
    }
}
