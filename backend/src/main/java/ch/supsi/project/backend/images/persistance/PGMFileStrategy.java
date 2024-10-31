package ch.supsi.project.backend.images.persistance;

import ch.supsi.project.backend.images.type.*;

import java.io.*;

public class PGMFileStrategy implements FileOperationStrategy, Converter<PGMImage>{
    private final static int MAX_VALUE = 255;

    private static PGMFileStrategy instance;

    private PGMFileStrategy() {
    }

    public static PGMFileStrategy getInstance() {
        if (instance == null) {
            instance = new PGMFileStrategy();
        }
        return instance;
    }

    @Override
    public ImageFile load(String filePath) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String magicNumber = reader.readLine();
            if (!magicNumber.equals(ImageType.PGM.getMagicNumber())) {
                throw new IOException("Invalid PGM file");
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

            int maxGray = Integer.parseInt(line);
            if (maxGray <= 0 || maxGray > 65535) {
                throw new IOException("Invalid max gray value in PGM file");
            }

            PGMImage pgmImage = new PGMImage(ImageType.fromMagicNumber(magicNumber),filePath, width, height, maxGray);

            // Read all pixelData
            StringBuilder pixelData = new StringBuilder();
            while ((line = reader.readLine()) != null) {
                pixelData.append(line).append(" ");
            }

            // Split pixel data
            String[] pixelValues = pixelData.toString().trim().split("\\s+");

            // Check if we have right number of pixel values
            if (pixelValues.length != width * height) {
                throw new IOException("Pixel data does not match expected width and height");
            }

            for (int y = 0; y < height; y++) {
                for (int x = 0; x < width; x++) {
                    int index = y * width + x;
                    int grayValue = Integer.parseInt(pixelValues[index]);

                    // Normalize
                    int normalizedGray = maxGray != MAX_VALUE ? (grayValue * MAX_VALUE) / maxGray : grayValue;

                    pgmImage.setPixel(x,y, new int[]{normalizedGray});
                }
            }
            return pgmImage;
        }
    }

    @Override
    public void save(ImageFile image, String filePath) throws IOException {
        if (!(image instanceof PGMImage)) {
            throw new IllegalArgumentException("Invalid image for PGM");
        }

        PGMImage pgmImage = (PGMImage) image;
        int maxGray = pgmImage.getMaxColor();


        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write(ImageType.PGM.getMagicNumber() + "\n");
            writer.write(pgmImage.getWidth() + " " + pgmImage.getHeight() + "\n");
            writer.write(maxGray + "\n");

            for (int y = 0; y < pgmImage.getHeight(); y++) {
                StringBuilder line = new StringBuilder();
                for (int x = 0; x < pgmImage.getWidth(); x++) {
                    int grayValue = pgmImage.getPixel(x,y)[0];

                    // Scale the Normalized gray value back to original
                    int originalGray = maxGray != MAX_VALUE ? (grayValue * maxGray) / MAX_VALUE : grayValue;

                    line.append(originalGray).append(" ");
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
    public PGMImage convert(PPMImage ppmImage) {
        int width = ppmImage.getWidth();
        int height = ppmImage.getHeight();
        int maxColor = ppmImage.getMaxColor();
        int maxGray = MAX_VALUE;

        PGMImage pgmImage = new PGMImage(ImageType.PGM, ppmImage.getFileName(), width, height, maxGray);

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int[] rgb = ppmImage.getPixel(x, y);

                // Convert RGB to grayscale
                int grayScale = (int) ((REDVALUE * rgb[0] + GREENVALUE * rgb[1] + BLUEVALUE * rgb[2])) * maxGray/ maxColor;
                pgmImage.setPixel(x, y, new int[]{grayScale});
            }
        }
        return pgmImage;
    }

    @Override
    public PGMImage convert(PGMImage pgmImage) {
        return pgmImage;
    }

    @Override
    public PGMImage convert(PBMImage pbmImage) {
        int width = pbmImage.getWidth();
        int height = pbmImage.getHeight();
        int maxGray = MAX_VALUE;
        PGMImage pgmImage = new PGMImage(ImageType.PGM, pbmImage.getFileName(), width, height, maxGray);

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int binaryValue = pbmImage.getPixel(x,y)[0];
                int grayScale = binaryValue == 1 ? maxGray : 0;
                pgmImage.setPixel(x, y, new int[]{grayScale});
            }
        }
        return pgmImage;
    }
}
