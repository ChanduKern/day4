public class records {

    public static void main(String[] args) {

        int[] records = { 10, -1, 20, 999, 30, 40 };

        for (int i = 0; i < records.length; i++) {

            if (records[i] == 999) {
                System.out.println("Critical error encountered. Stopping job.");
                break;
            }

            if (records[i] < 0) {
                System.out.println("Invalid record skipped.");
                continue;
            }

            System.out.println("Processing record: " + records[i]);
        }
    }
}
