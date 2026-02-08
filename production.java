public class production {

    public static void main(String[] args) {

        int maxUsers = 500;
        double threshold = 75.5;
        boolean featureEnabled = true;
        String environment = "PRODUCTION SOFTWARE";

        System.out.println("Environment      : " + environment);
        System.out.println("Max Users        : " + maxUsers);
        System.out.println("Threshold        : " + threshold);
        System.out.println("Feature Enabled  : " + featureEnabled);

        if (maxUsers > threshold) {
            System.out.println("WARNING: Max users exceed configured threshold!");
        } else {
            System.out.println("Configuration is within safe limits.");
        }
    }
}
