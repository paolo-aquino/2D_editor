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

            PPMImage ppmImage = new PPMImage(ImageType.fromMagicNumber(magicNumber), filePath, width, height, maxColor);

            // Read the full body of the file
            StringBuilder pixelData = new StringBuilder();
            while((line = reader.readLine()) != null) {
                pixelData.append(line).append(" ");
            }

            // Split all pixel values by whitespace
            String[] pixelValues = pixelData.toString().trim().split("\\s+");

            if (pixelValues.length != width * height * 3) {
                throw new IOException("Pixel data does not match expected width and height");
            }

            int index = 0;
            for (int y = 0; y < height; y++) {
                for (int x = 0; x < width; x++) {
                    int r = Integer.parseInt(pixelValues[index++]);
                    int g = Integer.parseInt(pixelValues[index++]);
                    int b = Integer.parseInt(pixelValues[index++]);

                    // We have to normalize the colors
                    if(maxColor != MAX_VALUE){
                        r = (r * MAX_VALUE) / maxColor;
                        g = (g * MAX_VALUE) / maxColor;
                        b = (b * MAX_VALUE) / maxColor;
                    }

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
        int maxColor = ppmImage.getMaxColor();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write(ImageType.PPM.getMagicNumber() + "\n");
            writer.write(ppmImage.getWidth() + " " + ppmImage.getHeight() + "\n");
            writer.write(maxColor + "\n");

            for (int y = 0; y < ppmImage.getHeight(); y++) {
                StringBuilder line = new StringBuilder();
                for (int x = 0; x < ppmImage.getWidth(); x++) {
                    int[] rgb = ppmImage.getPixel(x, y);

                    // Scale down values to original maxColor if needed
                    int r = (rgb[0] * maxColor) / MAX_VALUE;
                    int g = (rgb[1] * maxColor) / MAX_VALUE;
                    int b = (rgb[2] * maxColor) / MAX_VALUE;

                    line.append(r).append(" ").append(g).append(" ").append(b).append(" ");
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
        int maxColor = pgmImage.getMaxColor();

        PPMImage ppmImage = new PPMImage(ImageType.PPM, pgmImage.getFileName(), width, height, maxColor);

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int grayScale = pgmImage.getPixel(x,y)[0];

                // If maxColor differs from 255, we have to adjust it
                int rgbValue = (grayScale * MAX_VALUE) / maxColor;
                ppmImage.setPixel(x, y, new int[]{rgbValue, rgbValue, rgbValue});
            }
        }
        return ppmImage;
    }

    @Override
    public PPMImage convert(PBMImage pbmImage) {
        int width = pbmImage.getWidth();
        int height = pbmImage.getHeight();

        // PBM is binary, so we set the maxColor to 255 for full black/white
        int maxColor = MAX_VALUE;
        PPMImage ppmImage = new PPMImage(ImageType.PPM, pbmImage.getFileName(), width, height, maxColor);

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int binaryValue = pbmImage.getPixel(x,y)[0];
                int rgbValue = binaryValue == 1 ? maxColor : 0; // 1 = white, 0 = black
                ppmImage.setPixel(x, y, new int[]{rgbValue, rgbValue, rgbValue});
            }
        }
        return ppmImage;
    }
}
