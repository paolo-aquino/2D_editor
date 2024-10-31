package ch.supsi.project.backend.images.persistance;

import ch.supsi.project.backend.images.type.*;

import java.io.*;

public class PBMFileStrategy implements FileOperationStrategy, Converter<PBMImage>{

    private static PBMFileStrategy instance;
    private static final int THRESHOLD = 127; // Threshold for grayscale to binary
    private static final int MAX_VALUE = 1;

    private PBMFileStrategy() {
    }

    public static PBMFileStrategy getInstance() {
        if (instance == null) {
            instance = new PBMFileStrategy();
        }
        return instance;
    }

    @Override
    public ImageFile load(String filePath) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String magicNumber = reader.readLine().trim();
            if (!magicNumber.equals(ImageType.PBM.getMagicNumber())) {
                throw new IOException("Invalid PBM file");
            }

            String line;
            do {
                line = reader.readLine().trim();
            }while (line.startsWith("#") || line.isEmpty());

            String[] dimensions = line.split("\\s+");
            int width = Integer.parseInt(dimensions[0]);
            int height = Integer.parseInt(dimensions[1]);

            PBMImage pbmImage = new PBMImage(ImageType.fromMagicNumber(magicNumber),filePath, width, height, MAX_VALUE);

            // Read all pixel data
            StringBuilder pixelData = new StringBuilder();
            while ((line = reader.readLine()) != null) {
                pixelData.append(line).append(" ");
            }

            // Split all pixel values by whitespace
            String[] pixelValues = pixelData.toString().trim().split("\\s+");

            if (pixelValues.length != width * height) {
                throw new IOException("Pixel data does not match the specified dimensios");
            }

            for (int y=0; y<height; y++) {
                for (int x=0; x<width; x++) {
                    int index = y * width + x;
                    int binaryValue = Integer.parseInt(pixelValues[index]);
                    pbmImage.setPixel(x, y, new int[]{binaryValue});
                }
            }

            return pbmImage;
        }
    }

    @Override
    public void save(ImageFile image, String filePath) throws IOException {
        if (!(image instanceof PBMImage)) {
            throw new IllegalArgumentException("Invalid image type for PBM");
        }

        PBMImage pbmImage = (PBMImage) image;
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write(ImageType.PBM.getMagicNumber() + "\n");
            writer.write(pbmImage.getWidth() + " " + pbmImage.getHeight() + "\n");

            for (int y=0; y<pbmImage.getHeight(); y++) {
                StringBuilder line = new StringBuilder();
                for (int x=0; x<pbmImage.getWidth(); x++) {
                    line.append(pbmImage.getPixel(x, y)[0]).append(" ");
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
    public PBMImage convert(PPMImage ppmImage) {
        int width = ppmImage.getWidth();
        int height = ppmImage.getHeight();
        PBMImage pbmImage = new PBMImage(ImageType.PBM, ppmImage.getFileName(), width, height, MAX_VALUE);

        for (int y=0; y<height; y++) {
            for (int x=0; x<width; x++) {
                int[] rgb = ppmImage.getPixel(x, y);
                int grayScale = (int) (REDVALUE * rgb[0] + GREENVALUE * rgb[1] + BLUEVALUE * rgb[2]);
                int binaryValue = grayScale > THRESHOLD ? 1 : 0;
                pbmImage.setPixel(x,y, new int[]{binaryValue});
            }
        }
        return pbmImage;
    }

    @Override
    public PBMImage convert(PGMImage pgmImage) {
        int width = pgmImage.getWidth();
        int height = pgmImage.getHeight();
        PBMImage pbmImage = new PBMImage(ImageType.PBM, pgmImage.getFileName(), width, height, MAX_VALUE);

        for (int y=0; y<height; y++) {
            for (int x=0; x<width; x++) {
                int grayScale = pgmImage.getPixel(x, y)[0];
                int binaryValue = grayScale > THRESHOLD ? 1 : 0;
                pbmImage.setPixel(x,y, new int[]{binaryValue});
            }
        }
        return pbmImage;
    }

    @Override
    public PBMImage convert(PBMImage pbmImage) {
        return pbmImage;
    }
}
