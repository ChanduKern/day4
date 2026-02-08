public class billing {

    public static void main(String[] args) {

        double billAmount = 999.75;

        int storedAmount = (int) billAmount;

        double recalculatedAmount = storedAmount;

        System.out.println("Original Bill Amount (double) : " + billAmount);
        System.out.println("Stored Bill Amount (int)      : " + storedAmount);
        System.out.println("Recalculated Amount (double)  : " + recalculatedAmount);

        if (billAmount != storedAmount) {
            System.out.println("WARNING: Precision loss detected during type casting!");
        }
    }
}
