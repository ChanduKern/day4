public class access {

    public static void main(String[] args) {

        int age = 21;
        boolean vID = true;
        boolean ASubs = true;

        if (age >= 18 && vID && ASubs) {
            System.out.println("Access Granted");
        } else {
            System.out.println("Access Denied");
        }
    }
}
