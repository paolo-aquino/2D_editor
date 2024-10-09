package ch.supsi.project.backend.images;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class PBMFileStrategy implements FileOperationStrategy{
    @Override
    public ImageFile load(String filePath) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String magicNumber = reader.readLine().trim();
            if (!magicNumber.equals(FileType.PBM.getMagicNumber())) {
                throw new IOException("Invalid PBM file");
            }

            String line;
            do {
                line = reader.readLine().trim();
            }while (!line.startsWith("#"));

            String[] dimensions = line.split("\\s+");
            int width = Integer.parseInt(dimensions[0]);
            int height = Integer.parseInt(dimensions[1]);

            PBMImage pbmImage = new PBMImage(filePath, width, height);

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
        // TODO : implement save
    }
}
