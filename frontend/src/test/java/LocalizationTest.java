import ch.supsi.project.frontend.controller.LocalizationController;
import ch.supsi.project.frontend.model.LocalizationModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Locale;

public class LocalizationTest {

    private LocalizationModel localizationModel;
    private LocalizationController localizationController;

    @BeforeEach
    void setUp() {
        localizationModel = LocalizationModel.getInstance();
        //localizationController = new LocalizationController(localizationModel);
        localizationController = LocalizationController.createLocalizationController(localizationModel);
    }

    @Test
    void testLocalize(){
        localizationModel.init("i18n/messages", new Locale("en", "US"));

        assertEquals("Hello", localizationController.localize("greeting"));

        assertEquals("Goodbye", localizationController.localize("farewell"));
    }

    @Test
    void testInvalidKey(){
        localizationModel.init("i18n/messages", new Locale("en", "US"));
        assertEquals("unknown_key", localizationController.localize("unknown_key"));
    }
}
