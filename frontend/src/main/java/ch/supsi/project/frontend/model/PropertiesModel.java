package ch.supsi.project.frontend.model;

import java.io.IOException;
import java.util.Properties;

public class PropertiesModel implements PropertiesHandler {
    private static PropertiesModel instance = null;

    private String appName;
    private String version;
    private String buildTime;
    private String developers;

    private PropertiesModel() {
        final Properties properties = new Properties();

        try {
            properties.load(this.getClass().getClassLoader().getResourceAsStream("project.properties"));
            version = properties.getProperty("version");
            appName = properties.getProperty("app.name");
            buildTime = parseBuildTime(properties.getProperty("build.time"));

            developers = properties.getProperty("developers0") + System.lineSeparator() +
                    properties.getProperty("developers1") + System.lineSeparator() +
                    properties.getProperty("developers2");

        } catch (IOException ioe) {
            ioe.printStackTrace();
        }
    }

    public static PropertiesModel getInstance() {
        if (instance == null)
            instance = new PropertiesModel();
        return instance;
    }

    @Override
    public String getAppVersion() {
        return version;
    }

    @Override
    public String getAppBuildTime() {
        return buildTime;
    }

    @Override
    public String getAppName() {
        return appName;
    }

    @Override
    public String getAppDevelopers() {
        return developers;
    }

    @Override
    public boolean isInitialized() {
        return instance != null;
    }

    private String parseBuildTime(String buildTimeString) {
        try {
            String year = buildTimeString.substring(0, 4);
            String month = buildTimeString.substring(4, 6);
            String day = buildTimeString.substring(6, 8);
            String hour = buildTimeString.substring(9, 11);
            String minute = buildTimeString.substring(11, 13);

            return String.format("%s-%s-%s %s:%s", year, month, day, hour, minute);
        } catch (StringIndexOutOfBoundsException e) {
            e.printStackTrace();
            return "Invalid build time format";
        }
    }
}