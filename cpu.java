public class cpu {

    public static void main(String[] args) {

        double usedCPU = 65;
        double totalCPU = 100;

        double usedMemory = 6;
        double totalMemory = 8;

        double cpuUsage = (usedCPU / totalCPU) * 100;
        double memoryUsage = (usedMemory / totalMemory) * 100;

        String status = (cpuUsage >= 80 || memoryUsage >= 80)
                ? "CRITICAL"
                : "HEALTHY";

        System.out.println("CPU Usage: " + cpuUsage + "%");
        System.out.println("Memory Usage: " + memoryUsage + "%");
        System.out.println("System Status: " + status);
    }
}
