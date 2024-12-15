package ch.supsi.project.frontend.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.util.Properties;

import static org.junit.jupiter.api.Assertions.*;

public class PropertiesModelTest {

    private PropertiesModel propertiesModel;

    @BeforeEach
    void setUp() {
        // Reset singleton instance using reflection
        try {
            var instanceField = PropertiesModel.class.getDeclaredField("instance");
            instanceField.setAccessible(true);
            instanceField.set(null, null);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Failed to reset PropertiesModel singleton instance", e);
        }
    }

    @Test
    void testGetInstance_initializesPropertiesSuccessfully() {
        String mockPropertiesContent = """
            app.name=2D Image Editor
            version=1.0.0
            build.time=20240612-1210
            developers0=Paolo Aquino
            developers1=Alex Petralli
            developers2=Kevin Quarenghi
            """;

        loadMockProperties(mockPropertiesContent);

        propertiesModel = PropertiesModel.getInstance();

        assertEquals("2D Image Editor", propertiesModel.getAppName(), "App name should match '2D Image Editor'");
        assertEquals("1.0.0", propertiesModel.getAppVersion(), "Version should match '1.0.0'");
        assertEquals("2024-06-12 12:10", propertiesModel.getAppBuildTime(), "Build time should be formatted correctly");

        String expectedDevelopers = "Paolo Aquino" + System.lineSeparator() +
                "Alex Petralli" + System.lineSeparator() +
                "Kevin Quarenghi";

        assertEquals(expectedDevelopers, propertiesModel.getAppDevelopers(), "Developers list should concatenate correctly");
    }




    @Test
    void testParseBuildTime_withValidFormat() {
        propertiesModel = PropertiesModel.getInstance();
        String formattedBuildTime = propertiesModel.parseBuildTime("20240612-1210");

        assertEquals("2024-06-12 12:10", formattedBuildTime, "Build time should be formatted correctly");
    }

    @Test
    void testParseBuildTime_withInvalidFormat() {
        propertiesModel = PropertiesModel.getInstance();
        assertEquals("Invalid build time format", propertiesModel.parseBuildTime("invalid"));
        assertEquals("Invalid build time format", propertiesModel.parseBuildTime(null));
    }

    @Test
    void testGetInstance_returnsSameInstance() {
        PropertiesModel firstInstance = PropertiesModel.getInstance();
        PropertiesModel secondInstance = PropertiesModel.getInstance();

        assertSame(firstInstance, secondInstance, "Both instances should be the same");
    }

    @Test
    void testPropertiesInitialization_withMissingKeys() {
        // Simulate incomplete properties content
        String incompletePropertiesContent = """
                app.name=2D Image Editor
                """;

        loadMockProperties(incompletePropertiesContent);

        propertiesModel = PropertiesModel.getInstance();

        assertEquals("2D Image Editor", propertiesModel.getAppName(), "App name should match '2D Image Editor'");
        assertNull(propertiesModel.getAppVersion(), "Version should be null if missing in properties");
        assertEquals("Invalid build time format", propertiesModel.getAppBuildTime(), "Default error message should be returned");
        assertEquals("", propertiesModel.getAppDevelopers(), "Developers should be an empty string when all keys are missing");
    }

    private void loadMockProperties(String propertiesContent) {
        try {
            var stream = new ByteArrayInputStream(propertiesContent.getBytes());
            Properties properties = new Properties();
            properties.load(stream);

            var propertiesModelInstance = PropertiesModel.getInstance();
            var instanceField = PropertiesModel.class.getDeclaredField("instance");
            instanceField.setAccessible(true);
            instanceField.set(null, propertiesModelInstance);

            var appNameField = PropertiesModel.class.getDeclaredField("appName");
            appNameField.setAccessible(true);
            appNameField.set(propertiesModelInstance, properties.getProperty("app.name"));

            var versionField = PropertiesModel.class.getDeclaredField("version");
            versionField.setAccessible(true);
            versionField.set(propertiesModelInstance, properties.getProperty("version"));

            var buildTimeField = PropertiesModel.class.getDeclaredField("buildTime");
            buildTimeField.setAccessible(true);
            buildTimeField.set(propertiesModelInstance,
                    propertiesModelInstance.parseBuildTime(properties.getProperty("build.time")));

            var developersField = PropertiesModel.class.getDeclaredField("developers");
            developersField.setAccessible(true);
            String developers = String.format("%s%n%s%n%s",
                    properties.getProperty("developers0", "").trim(),
                    properties.getProperty("developers1", "").trim(),
                    properties.getProperty("developers2", "").trim()).trim();
            developersField.set(propertiesModelInstance, developers);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load mock properties", e);
        }
    }
}
