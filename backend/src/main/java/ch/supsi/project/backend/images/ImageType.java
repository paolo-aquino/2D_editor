package ch.supsi.project.backend.images;

import java.awt.*;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public enum ImageType {
    PBM("P1"),
    PGM("P2"),
    PPM("P3");

    private final String magicNumber;

    private ImageType(String magicNumber) {
        this.magicNumber = magicNumber;
    }

    public String getMagicNumber() {
        return magicNumber;
    }

    public static ImageType fromMagicNumber(String magicNumber) {
        for (ImageType imageType : ImageType.values()) {
            if (imageType.getMagicNumber().equals(magicNumber)) {
                return imageType;
            }
        }
        throw new IllegalArgumentException("Unsupported magic number: " + magicNumber);
    }

    public static ImageType readMagicNumber(String filePath) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String magicNumber = reader.readLine();

            if (magicNumber == null) {
                throw new IOException("Empty file");
            }

            return fromMagicNumber(magicNumber.trim());
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
