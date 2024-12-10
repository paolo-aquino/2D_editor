package ch.supsi.project.frontend.model;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class PropertiesModel implements PropertiesHandler {
    private static PropertiesModel instance = null;

    private String appName;
    private String version;
    private String buildTime;
    private final List<Developer> developers;

    private PropertiesModel() {
        final Properties properties = new Properties();
        developers = new ArrayList<>();

        try {
            properties.load(this.getClass().getClassLoader().getResourceAsStream("project.properties"));
            version = properties.getProperty("version");
            appName = properties.getProperty("app.name");
            buildTime = parseBuildTime(properties.getProperty("build.time"));

            // Parse developers string
            String developersStr = properties.getProperty("developers");
            System.out.println("aaaa" + developersStr);
            if (developersStr != null && !developersStr.isEmpty()) {
                String[] developerEntries = developersStr.split(",");
                for (String entry : developerEntries) {
                    String[] developerData = entry.split(":");
                    if (developerData.length == 2) {
                        String name = developerData[0].trim();
                        String role = developerData[1].trim();
                        developers.add(new Developer(name, role));
                    }
                }
            }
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
        StringBuilder formattedDevelopers = new StringBuilder();

        for (Developer developer : developers) {
            formattedDevelopers.append("Developer: ")
                    .append(developer.getName())
                    .append(", Role: ")
                    .append(developer.getRole())
                    .append("\n");
        }

        return formattedDevelopers.toString();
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
    // Inner class for Developer
    public static class Developer {

        private String name;
        private String role;

        public Developer(String name, String role) {
            this.name = name;
            this.role = role;
        }

        public String getName() {
            return name;
        }

        public String getRole() {
            return role;
        }
    }
}