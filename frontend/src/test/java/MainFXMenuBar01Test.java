import com.sun.javafx.scene.control.ContextMenuContent;
import javafx.scene.control.MenuItem;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.testfx.api.FxAssert.verifyThat;
import static org.testfx.matcher.base.NodeMatchers.isVisible;

public class MainFXMenuBar01Test extends AbstractMainGUITest {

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
            clickOn("#fileOpen");

            

        });
    }
}
