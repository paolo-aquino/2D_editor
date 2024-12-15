package ch.supsi.project.frontend;

import ch.supsi.project.frontend.model.UserPreferences;
import javafx.scene.input.KeyCode;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import static org.testfx.api.FxAssert.verifyThat;
import static org.testfx.matcher.base.WindowMatchers.isFocused;
import static org.testfx.matcher.base.WindowMatchers.isNotFocused;

public class MainFXMenuBar01Test extends AbstractMainGUITest {
    private static final Path basePath = Paths.get("").toAbsolutePath();

    private static final String targetPath = "src/main/resources/assets/test_images/";

    private static final String tmpPrefix = "tmp";
    private static final String PPM = "cervoppm.ppm";
    private static final String PGM = "cervopgm.pgm";
    private static final String PBM = "cervopbm.pbm";

    private static final Path userPreferenceFolder = UserPreferences.getInstance().getUserDefaultDirectoryPath().toFile().toPath();

    //DO NOT USE WITH MAVEN
    @Test
    public void walkThrough() {
        testVisibility();
        testOpenFile();
        testOperatrion();
        testUndo();
        testSave();
        testAboutAndLanguage();
        testQuit();
    }

    private void testVisibility() {
        step("test Visibility", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#fileMenu");
            sleep(SLEEP_INTERVAL);
            clickOn("#fileOpen");
            verifyThat(stage, isNotFocused());
            push(KeyCode.ESCAPE);
            verifyThat(stage, isFocused());
        });
    }

    private void testOpenFile() {
        step("test Open File", () -> {
            try {
                Path path = MainFXMenuBar01Test.copyFileToDirectory(basePath.resolve(targetPath + PBM), userPreferenceFolder);
                sleep(SLEEP_INTERVAL);
                clickOn("#fileMenu");
                sleep(SLEEP_INTERVAL);
                clickOn("#fileOpen");
                verifyThat(stage, isNotFocused());

                sleep(SLEEP_INTERVAL + 100);
                for (char c : path.getFileName().toString().toCharArray()) {
                    if (Character.isLetterOrDigit(c)) {
                        push(KeyCode.getKeyCode(String.valueOf(c).toUpperCase()));
                    } else if (c == '.') {
                        push(KeyCode.PERIOD); // Simulate typing '.'
                    } else {
                        System.err.println("Unhandled character: " + c);
                    }
                }
                sleep(SLEEP_INTERVAL);
                push(KeyCode.ENTER);

                MainFXMenuBar01Test.deleteFile(path);
            } catch (IOException e) {
                e.printStackTrace();
            }
        });
    }

    private void testOperatrion() {
        step("testOperation", () -> {
            //DROPDOWN HISTORY
            sleep(SLEEP_INTERVAL);
            clickOn("#dropdownButton");
            sleep(SLEEP_INTERVAL);
            clickOn("#dropdownButton");

            //FLIP
            sleep(SLEEP_INTERVAL);
            clickOn("#flipButtonH");
            sleep(SLEEP_INTERVAL);
            clickOn("#addFunction");
            sleep(SLEEP_INTERVAL);
            clickOn("#flipButtonV");
            sleep(SLEEP_INTERVAL);
            clickOn("#addFunction");

            //NEGATIVE
            sleep(SLEEP_INTERVAL);
            clickOn("#negativeButton");
            sleep(SLEEP_INTERVAL);
            clickOn("#addFunction");

            //ROTATE
            sleep(SLEEP_INTERVAL);
            clickOn("#rotateButtonL");
            sleep(SLEEP_INTERVAL);
            clickOn("#addFunction");
            sleep(SLEEP_INTERVAL);
            clickOn("#rotateButtonR");
            sleep(SLEEP_INTERVAL);
            clickOn("#addFunction");

            //EXECUTE
            sleep(SLEEP_INTERVAL);
            clickOn("#runButton");
        });
    }

    private void testSave() {
        step("test Save, Save As and New", () -> {
            //SAVE
            sleep(SLEEP_INTERVAL);
            clickOn("#fileMenu");
            sleep(SLEEP_INTERVAL);
            clickOn("#fileSave");

            //SAVE AS
            sleep(SLEEP_INTERVAL);
            clickOn("#fileMenu");
            sleep(SLEEP_INTERVAL);
            clickOn("#fileSaveAs");
            push(KeyCode.ESCAPE);
        });
    }

    private void testUndo() {
        step("test Undo", () -> {
            //UNDO
            sleep(SLEEP_INTERVAL);
            clickOn("#editMenu");
            sleep(SLEEP_INTERVAL);
            clickOn("#editUndo");
        });
    }

    private void testAboutAndLanguage() {
        step("test about and Language", () -> {
            //ABOUT
            sleep(SLEEP_INTERVAL);
            clickOn("#helpMenu");
            sleep(SLEEP_INTERVAL + 1000);
            clickOn("#helpAbout");
            sleep(SLEEP_INTERVAL);
            push(KeyCode.ESCAPE);

            //HELP
            sleep(SLEEP_INTERVAL);
            clickOn("#helpMenu");
            sleep(SLEEP_INTERVAL + 1000);
            clickOn("#helpHelp");
            sleep(SLEEP_INTERVAL);
            push(KeyCode.ESCAPE);

            //EDITLANGUAGE
            sleep(SLEEP_INTERVAL);
            clickOn("#editMenu");
            sleep(SLEEP_INTERVAL);
            clickOn("#editLanguage");
            sleep(SLEEP_INTERVAL);
            push(KeyCode.ESCAPE);


            sleep(SLEEP_INTERVAL);
            drag("#logLine").moveBy(0, -100).drop();

        });
    }

    private void testQuit() {
        step("test Quit", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#fileMenu");
            sleep(SLEEP_INTERVAL);
            clickOn("#fileNew");
            sleep(SLEEP_INTERVAL);
            push(KeyCode.ENTER);

            //QUIT
            sleep(SLEEP_INTERVAL);
            clickOn("#fileMenu");
            sleep(SLEEP_INTERVAL);
            clickOn("#fileQuit");


        });
    }

    private static Path copyFileToDirectory(Path sourcePath, Path destinationDir) throws IOException {
        if (!Files.exists(destinationDir)) {
            Files.createDirectory(destinationDir);
        }

        Path destinationPath = destinationDir.resolve(sourcePath.getFileName());
        //Path tempFile = Files.createTempFile("", getFileExtension(sourcePath));
        Path path = Files.copy(sourcePath, destinationPath, StandardCopyOption.REPLACE_EXISTING);
        return path;
    }

    private static String getFileExtension(Path path) {
        String fileName = path.getFileName().toString();
        int lastDotIndex = fileName.lastIndexOf('.');
        if (lastDotIndex > 0 && lastDotIndex < fileName.length() - 1) {
            return fileName.substring(lastDotIndex + 1);
        }
        return "";
    }

    private static void deleteFile(Path path) throws IOException {
        if (Files.exists(path)) {
            Files.delete(path);
        }
    }

}