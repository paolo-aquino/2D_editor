package ch.supsi.project.backend.images.persistance;

import ch.supsi.project.backend.images.type.ImageFile;
import ch.supsi.project.backend.images.type.ImageType;
import ch.supsi.project.backend.images.type.PBMImage;

import java.io.*;

public class PBMFileStrategy implements FileOperationStrategy{

    private static PBMFileStrategy instance;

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

            PBMImage pbmImage = new PBMImage(ImageType.fromMagicNumber(magicNumber),filePath, width, height);

            for (int y=0; y<height; y++) {
                line = reader.readLine();
                if (line == null) {
                    throw new IOException("Invalid PBM file");
                }
                String[] pixelValues = line.trim().split("\\s+");
                for (int x=0; x<width; x++) {
                    pbmImage.setPixel(x, y, new int[]{Integer.parseInt(pixelValues[x])});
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
    public ImageFile convert(ImageFile image) {
        throw new UnsupportedOperationException("PBM cannot be converted further");
    }
}
