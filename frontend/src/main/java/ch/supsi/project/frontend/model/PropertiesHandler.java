package ch.supsi.project.frontend.model;

import java.util.List;

public interface PropertiesHandler extends Handler {
    String getAppName();
    String getAppVersion();
    String getAppDevelopers();
    String getAppBuildTime();
}