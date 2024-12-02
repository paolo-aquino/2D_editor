import org.junit.jupiter.api.Test;
import org.testfx.matcher.control.TextInputControlMatchers;

import static org.testfx.api.FxAssert.verifyThat;
import static org.testfx.matcher.base.NodeMatchers.isVisible;

public class MainFxTest0 extends AbstractMainGUITest{
    @Test
    public void walkThrough() {

    }
    private void testMainScene() {
        step("main scene", () -> {

            // Center Pane
                //imageview
            verifyThat("#message", isVisible());
            verifyThat("#imageCanvas", isVisible());

                //logHistory
            verifyThat("#listView", isVisible());

            // Left Pane
                // instruction
            verifyThat("#description", TextInputControlMatchers.hasText(""));
            verifyThat("#imageContainer", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));
            verifyThat("#image", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));
            verifyThat("#addFunction", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));

                // Toolbar
            verifyThat("#flipButtonH", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));
            verifyThat("#flipButtonV", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));
            verifyThat("#negativeButton", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));
            verifyThat("#rotateButtonL", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));
            verifyThat("#rotateButtonR", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));

            // MenuBar
                // Edit menubar
            verifyThat("#editUndo", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));
            verifyThat("#editLanguage", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));

                // File menubar
            verifyThat("#fileNew", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));
            verifyThat("#fileOpen", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));
            verifyThat("#fileSave", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));
            verifyThat("#fileSaveAs", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));
            verifyThat("#fileQuit", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));

                // Help menubar
            verifyThat("#helpAbout", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));

            // Right Pane
                // HistoryButton
            verifyThat("#textField", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));
            verifyThat("#dropdownButton", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));

                //pipelinelist
            verifyThat("#pipeline", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));
            verifyThat("#listView", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));

                //RunButton
            verifyThat("#runButton", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));
        });
    }
}
