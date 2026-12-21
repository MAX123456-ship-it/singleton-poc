public class AppConfig {
    private static AppConfig instance;
    private String schoolName;

    private AppConfig() {
        schoolName = "Shaanxi University of Technology";
        System.out.println("AppConfig instance created.");
    }

    public static AppConfig getInstance() {
        if (instance == null) {
            instance = new AppConfig();
        }
        return instance;
    }

    public String getSchoolName() {
        return schoolName;
    }

    public static void main(String[] args) {
        AppConfig c1 = AppConfig.getInstance();
        AppConfig c2 = AppConfig.getInstance();

        System.out.println("School: " + c1.getSchoolName());
        System.out.println("Same object? " + (c1 == c2));
    }
}
