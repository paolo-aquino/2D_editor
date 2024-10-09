package ch.supsi.project.backend.images;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class PPMFileStrategy implements FileOperationStrategy{
    @Override
    public ImageFile load(String filePath) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String magicNumber = reader.readLine();
            if (!magicNumber.equals(FileType.PPM.getMagicNumber())) {
                throw new IOException(String.format("Invalid PPM file format"));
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

            int maxColor = Integer.parseInt(line);
            if (maxColor != 255){
                throw new IOException("Invalid max color format");
            }

            PPMImage ppmImage = new PPMImage(filePath, width, height);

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
        // TODO: Add logic to save PPM files
    }
}
