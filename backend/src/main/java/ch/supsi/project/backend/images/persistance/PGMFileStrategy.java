package ch.supsi.project.backend.images.persistance;

import ch.supsi.project.backend.images.type.ImageFile;
import ch.supsi.project.backend.images.type.ImageType;
import ch.supsi.project.backend.images.type.PBMImage;
import ch.supsi.project.backend.images.type.PGMImage;

import java.io.*;

public class PGMFileStrategy implements FileOperationStrategy{
    private final static int MAX_VALUE = 255;

    private static PGMFileStrategy instance;

    private static final int THRESHOLD = 128;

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
            if (maxGray > 255) {
                throw new IOException("Invalid PGM file");
            }

            PGMImage pgmImage = new PGMImage(ImageType.fromMagicNumber(magicNumber),filePath, width, height);

            for (int y = 0; y < height; y++) {
                line = reader.readLine();
                if (line == null) {
                    throw new IOException("Invalid PGM file");
                }
                String[] pixelsValues = line.trim().split("\\s+");
                for (int x = 0; x < width; x++) {
                    pgmImage.setPixel(x,y, new int[]{Integer.parseInt(pixelsValues[x])});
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
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write(ImageType.PGM.getMagicNumber() + "\n");
            writer.write(pgmImage.getWidth() + " " + pgmImage.getHeight() + "\n");
            writer.write(MAX_VALUE + "\n");

            for (int y = 0; y < pgmImage.getHeight(); y++) {
                StringBuilder line = new StringBuilder();
                for (int x = 0; x < pgmImage.getWidth(); x++) {
                    line.append(pgmImage.getPixel(x, y)[0]).append(" ");
                }
                writer.write(line.toString().trim() + "\n");
            }
        }
    }

    @Override
    public ImageFile convert(ImageFile image) {
        if (!(image instanceof PGMImage)) {
            throw new IllegalArgumentException("Invalid image for PGM");
        }

        PGMImage pgmImage = (PGMImage) image;
        int width = pgmImage.getWidth();
        int height = pgmImage.getHeight();
        PBMImage pbmImage = new PBMImage(ImageType.PBM, pgmImage.getFileName(), width, height);

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int[] greyScale = pgmImage.getPixel(x, y);
                int binaryValue = greyScale[0] > THRESHOLD ? 1 : 0;
                pbmImage.setPixel(x, y, new int[]{binaryValue});
            }
        }
        return pbmImage;
    }
}
