class ApplicationConfiguration {
    static String appName;
    static String version;
    static int maxSessions;

    static {
        appName = "Student Portal";
        version = "2.0";
        maxSessions = 100;
        System.out.println("Application configuration loaded.");
    }

    static void display() {
        System.out.println("Application Name: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum Sessions: " + maxSessions);
    }

    static boolean supportsVersion(String requiredVersion) {
        return version.equals(requiredVersion);
    }

    public static void main(String[] args) {
        ApplicationConfiguration.display();
        System.out.println("Supports version 2.0: "
                + ApplicationConfiguration.supportsVersion("2.0"));
    }
}
