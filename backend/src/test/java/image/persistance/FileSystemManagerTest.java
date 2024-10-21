package image.persistance;

import ch.supsi.project.backend.images.persistance.FileSystemManager;
import ch.supsi.project.backend.images.type.ImageFile;
import ch.supsi.project.backend.images.type.PBMImage;
import ch.supsi.project.backend.images.type.PGMImage;
import ch.supsi.project.backend.images.type.PPMImage;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.*;

public class FileSystemManagerTest {
    private FileSystemManager manager;

    @BeforeEach
    void setUp() {
        manager = FileSystemManager.getInstance();
    }

    @Test
    void testLoadAndSavePBMImage() throws IOException {
        File tempFile = File.createTempFile("test", ".pbm");
        tempFile.deleteOnExit();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
            writer.write("P1\n");
            writer.write("3 3\n");
            writer.write("1 0 1\n");
            writer.write("0 1 0\n");
            writer.write("1 0 1\n");
        }

        ImageFile image = manager.loadImage(tempFile.getAbsolutePath());
        assertTrue(image instanceof PBMImage);

        assertEquals(1, image.getPixel(0,0)[0]);
        assertEquals(1, image.getPixel(1,1)[0]);

        File outTempFile = File.createTempFile("output", ".pbm");
        outTempFile.deleteOnExit();
        manager.saveImage(image, outTempFile.getAbsolutePath());

        try (BufferedReader reader = new BufferedReader(new FileReader(outTempFile))) {
            assertEquals("P1", reader.readLine().trim());
            assertEquals("3 3", reader.readLine().trim());
            assertEquals("1 0 1", reader.readLine().trim());
        }
    }

    @Test
    void testLoadAndSavePGMImage() throws IOException {
        File tempFile = File.createTempFile("test", ".pgm");
        tempFile.deleteOnExit();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
            writer.write("P2\n");
            writer.write("3 3\n");
            writer.write("255\n");
            writer.write("100 150 200\n");
            writer.write("50 75 100\n");
            writer.write("0 50 255\n");
        }

        ImageFile image = manager.loadImage(tempFile.getAbsolutePath());
        assertTrue(image instanceof PGMImage);

        assertEquals(100, image.getPixel(0, 0)[0]);
        assertEquals(255, image.getPixel(2, 2)[0]);

        File outTempFile = File.createTempFile("output", ".pgm");
        outTempFile.deleteOnExit();
        manager.saveImage(image, outTempFile.getAbsolutePath());

        try (BufferedReader reader = new BufferedReader(new FileReader(outTempFile))) {
            assertEquals("P2", reader.readLine().trim());
            assertEquals("3 3", reader.readLine().trim());
            assertEquals("255", reader.readLine().trim());
            assertEquals("100 150 200", reader.readLine().trim());
            assertEquals("50 75 100", reader.readLine().trim());
            assertEquals("0 50 255", reader.readLine().trim());
        }
    }

    @Test
    void testLoadAndSavePPMImage() throws IOException {
        File tempFile = File.createTempFile("test", ".pmm");
        tempFile.deleteOnExit();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
            writer.write("P3\n");
            writer.write("2 2\n");
            writer.write("255\n");
            writer.write("255 0 0 0 255 0\n");
            writer.write("0 0 255 255 255 255\n");
        }

        ImageFile image = manager.loadImage(tempFile.getAbsolutePath());
        assertTrue(image instanceof PPMImage);

        assertArrayEquals(new int[]{255, 0, 0}, image.getPixel(0, 0));
        assertArrayEquals(new int[]{255, 255, 255}, image.getPixel(1, 1));

        File outTempFile = File.createTempFile("output", ".ppm");
        outTempFile.deleteOnExit();
        manager.saveImage(image, outTempFile.getAbsolutePath());

        try (BufferedReader reader = new BufferedReader(new FileReader(outTempFile))) {
            assertEquals("P3", reader.readLine().trim());
            assertEquals("2 2", reader.readLine().trim());
            assertEquals("255", reader.readLine().trim());
            assertEquals("255 0 0 0 255 0", reader.readLine().trim());
            assertEquals("0 0 255 255 255 255", reader.readLine().trim());
        }
    }

    @Test
    void testConvertPPMToPGM() throws IOException {
        File tempFile = File.createTempFile("test", ".ppm");
        tempFile.deleteOnExit();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
            writer.write("P3\n");
            writer.write("2 2\n");
            writer.write("255\n");
            writer.write("255 0 0 0 255 0\n");
            writer.write("0 0 255 255 255 255\n");
        }

        ImageFile ppmImage = manager.loadImage(tempFile.getAbsolutePath());
        assertTrue(ppmImage instanceof PPMImage);

        File convertedFile = File.createTempFile("converted", ".pgm");
        convertedFile.deleteOnExit();
        ImageFile convertedImage = manager.convertImage(ppmImage);

        manager.saveImage(convertedImage, convertedFile.getAbsolutePath());
        try (BufferedReader reader = new BufferedReader(new FileReader(convertedFile))) {
            assertEquals("P2", reader.readLine().trim());
            assertEquals("2 2", reader.readLine().trim());
            assertEquals("255", reader.readLine().trim());
            assertEquals("76 149", reader.readLine().trim());
            assertEquals("29 255", reader.readLine().trim());
        }
    }

    @Test
    void testConvertPGMToPBM() throws IOException {
        File tempFile = File.createTempFile("test", ".pgm");
        tempFile.deleteOnExit();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
            writer.write("P2\n");
            writer.write("2 2\n");
            writer.write("255\n");
            writer.write("100 150\n");
            writer.write("200 50\n");
        }

        ImageFile pgmImage = manager.loadImage(tempFile.getAbsolutePath());
        assertTrue(pgmImage instanceof PGMImage);

        File convertedFile = File.createTempFile("converted", ".pbm");
        convertedFile.deleteOnExit();
        ImageFile convertedImage = manager.convertImage(pgmImage);

        manager.saveImage(convertedImage, convertedFile.getAbsolutePath());

        try (BufferedReader reader = new BufferedReader(new FileReader(convertedFile))) {
            assertEquals("P1", reader.readLine().trim());
            assertEquals("2 2", reader.readLine().trim());
            assertEquals("0 1", reader.readLine().trim());
            assertEquals("1 0", reader.readLine().trim());
        }
    }
}
