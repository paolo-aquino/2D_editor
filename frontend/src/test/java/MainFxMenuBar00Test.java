import com.sun.javafx.scene.control.ContextMenuContent;
import javafx.scene.control.MenuItem;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.testfx.api.FxAssert.verifyThat;
import static org.testfx.matcher.base.NodeMatchers.isVisible;

public class MainFxMenuBar00Test extends AbstractMainGUITest {
    @Test
    public void walkThrough() {
        testMainScene();
        testFileMenu();
        testEditMenu();
        testHelpMenu();
    }

    private void testMainScene() {
        step("main scene", () -> {
            verifyThat("#fileMenu", isVisible());
            verifyThat("#editMenu", isVisible());
            verifyThat("#helpMenu", isVisible());


//            // Center Pane
//                //imageview
//            verifyThat("#message", isVisible());
//            verifyThat("#imageCanvas", isVisible());
//
//                //logHistory
//            verifyThat("#listView", isVisible());
//
//            // Left Pane
//                // instruction
//            verifyThat("#description", TextInputControlMatchers.hasText(""));
//            verifyThat("#imageContainer", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));
//            verifyThat("#image", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));
//            verifyThat("#addFunction", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));
//
//                // Toolbar
//            verifyThat("#flipButtonH", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));
//            verifyThat("#flipButtonV", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));
//            verifyThat("#negativeButton", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));
//            verifyThat("#rotateButtonL", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));
//            verifyThat("#rotateButtonR", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));
//
//            // MenuBar
//                // Edit menubar
//            verifyThat("#editUndo", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));
//            verifyThat("#editLanguage", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));
//
//                // File menubar
//            verifyThat("#fileNew", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));
//            verifyThat("#fileOpen", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));
//            verifyThat("#fileSave", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));
//            verifyThat("#fileSaveAs", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));
//            verifyThat("#fileQuit", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));
//
//                // Help menubar
//            verifyThat("#helpAbout", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));
//
//            // Right Pane
//                // HistoryButton
//            verifyThat("#textField", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));
//            verifyThat("#dropdownButton", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));
//
//                //pipelinelist
//            verifyThat("#pipeline", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));
//            verifyThat("#listView", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));
//
//                //RunButton
//            verifyThat("#runButton", TextInputControlMatchers.hasText("Language set to English" + System.lineSeparator()));
        });
    }

    private void testFileMenu() {
        step("file menu", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#fileMenu");
            sleep(SLEEP_INTERVAL);

            MenuItem fileNewMenuItem = lookup("#fileNew").queryAs(ContextMenuContent.MenuItemContainer.class).getItem();
            Assertions.assertTrue(fileNewMenuItem.isVisible());
            Assertions.assertFalse(fileNewMenuItem.isDisable());

            MenuItem fileOpenMenuItem = lookup("#fileOpen").queryAs(ContextMenuContent.MenuItemContainer.class).getItem();
            Assertions.assertTrue(fileOpenMenuItem.isVisible());
            Assertions.assertFalse(fileOpenMenuItem.isDisable());

            MenuItem fileSaveMenuItem = lookup("#fileSave").queryAs(ContextMenuContent.MenuItemContainer.class).getItem();
            Assertions.assertTrue(fileSaveMenuItem.isVisible());
            Assertions.assertTrue(fileSaveMenuItem.isDisable());

            MenuItem fileSaveAsMenuItem = lookup("#fileSaveAs").queryAs(ContextMenuContent.MenuItemContainer.class).getItem();
            Assertions.assertTrue(fileSaveAsMenuItem.isVisible());
            Assertions.assertTrue(fileSaveAsMenuItem.isDisable());

            MenuItem fileQuitMenuItem = lookup("#fileQuit").queryAs(ContextMenuContent.MenuItemContainer.class).getItem();
            Assertions.assertTrue(fileQuitMenuItem.isVisible());
            Assertions.assertFalse(fileQuitMenuItem.isDisable());

            // close menu
            sleep(SLEEP_INTERVAL);
            clickOn("#fileMenu");
        });
    }

    private void testEditMenu() {
        step("edit menu", () -> {
            // open menu
            sleep(SLEEP_INTERVAL);
            clickOn("#editMenu");
            sleep(SLEEP_INTERVAL);

            MenuItem doMenuItem = lookup("#editUndo").queryAs(ContextMenuContent.MenuItemContainer.class).getItem();
            Assertions.assertTrue(doMenuItem.isVisible());
            Assertions.assertTrue(doMenuItem.isDisable());

            MenuItem doElseMenuItem = lookup("#editLanguage").queryAs(ContextMenuContent.MenuItemContainer.class).getItem();
            Assertions.assertTrue(doElseMenuItem.isVisible());
            Assertions.assertFalse(doElseMenuItem.isDisable());

            // close menu
            sleep(SLEEP_INTERVAL);
            clickOn("#editMenu");
        });
    }

    private void testHelpMenu() {
        step("help menu", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#helpMenu");
            sleep(SLEEP_INTERVAL);

            MenuItem helpMenuItem = lookup("#helpAbout").queryAs(ContextMenuContent.MenuItemContainer.class).getItem();
            Assertions.assertTrue(helpMenuItem.isVisible());
            Assertions.assertFalse(helpMenuItem.isDisable());

            // close menu
            sleep(SLEEP_INTERVAL);
            clickOn("#helpMenu");
        });
    }
}