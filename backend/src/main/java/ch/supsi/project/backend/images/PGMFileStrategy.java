package ch.supsi.project.backend.images;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class PGMFileStrategy implements FileOperationStrategy{
    @Override
    public ImageFile load(String filePath) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String magicNumber = reader.readLine();
            if (!magicNumber.equals(FileType.PGM.getMagicNumber())) {
                throw new IOException("Invalid PGM file");
            }

            String line;
            do {
                line = reader.readLine().trim();
            }while (line.startsWith("#"));

            String[] dimensions = line.split("\\s+");
            int width = Integer.parseInt(dimensions[0]);
            int height = Integer.parseInt(dimensions[1]);

            do {
                line = reader.readLine().trim();
            }while (line.startsWith("#"));

            int maxGray = Integer.parseInt(line);
            if (maxGray > 255) {
                throw new IOException("Invalid PGM file");
            }

            PGMImage pgmImage = new PGMImage(filePath, width, height);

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
        // TODO: Add logic to save PGM files
    }
}
