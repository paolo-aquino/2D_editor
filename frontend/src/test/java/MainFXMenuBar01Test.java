import ch.supsi.project.frontend.model.UserPreferences;
import com.sun.javafx.scene.control.ContextMenuContent;
import javafx.scene.control.MenuItem;
import javafx.scene.input.KeyCode;
import javafx.scene.robot.Robot;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import static org.testfx.api.FxAssert.verifyThat;
import static org.testfx.matcher.base.NodeMatchers.isVisible;
import static org.testfx.matcher.base.WindowMatchers.isFocused;
import static org.testfx.matcher.base.WindowMatchers.isNotFocused;

public class MainFXMenuBar01Test extends AbstractMainGUITest {
    private static final Path basePath = Paths.get("").toAbsolutePath();

    private static final String targetPath = "src/main/resources/assets/test_images/";


    private static final String tmpPrefix="tmp_";
    private static final String PPM ="blackbuck.ascii.ppm";
    private static final String PGM = "cervino_pgm.pgm";
    private static final String PBM = "cervp_pbm.pbm";

    private static final Path userPreferenceFolder = UserPreferences.getInstance().getUserDefaultDirectoryPath().toFile().toPath();


    @Test
    public void walkThrough() {
        testViewWhenFile();
    }

    private void testViewWhenFile() {
        step("view when File", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#fileMenu");

            sleep(SLEEP_INTERVAL);
            clickOn("#fileNew");
            //verifyThat("#NewFileWindow", isVisible()); //TODO da verificare

            sleep(SLEEP_INTERVAL);
            clickOn("#fileMenu");
            sleep(SLEEP_INTERVAL);
            clickOn("#fileOpen");
            verifyThat(stage, isNotFocused());
            push(KeyCode.ESCAPE);
            verifyThat(stage, isFocused());
            try {
                Path path = MainFXMenuBar01Test.copyFileToDirectory(basePath.resolve(targetPath+PBM), userPreferenceFolder);
                sleep(SLEEP_INTERVAL);
                clickOn("#fileMenu");
                sleep(SLEEP_INTERVAL);
                clickOn("#fileOpen");
                verifyThat(stage, isNotFocused());

                sleep(SLEEP_INTERVAL+100);
                for (char c : path.getFileName().toString().toCharArray()) {
                    if (Character.isLetterOrDigit(c)) {
                        push(KeyCode.getKeyCode(String.valueOf(c).toUpperCase())); // Handle letters and digits
                    } else if (c == '_') {
                        push(KeyCode.SHIFT, KeyCode.MINUS); // Simulate typing '_'
                    } else if (c == '.') {
                        push(KeyCode.PERIOD); // Simulate typing '.'
                    } else {
                        System.err.println("Unhandled character: " + c);
                    }
                }
                sleep(1000);
                push(KeyCode.ENTER);

                MainFXMenuBar01Test.deleteFile(path);
            }catch (IOException e){
                e.printStackTrace();
            }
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
