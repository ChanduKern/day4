public class session {

    static int totalLogins = 0;

    int sessionId;

    public session(int sessionId) {
        this.sessionId = sessionId;
        totalLogins++;
    }

    public void printLoginInfo() {
        System.out.println("User Session ID : " + sessionId);
        System.out.println("Total Logins    : " + totalLogins);
        System.out.println("---------------------------");
    }

    public static void main(String[] args) {

        session user1 = new session(101);
        user1.printLoginInfo();

        session user2 = new session(102);
        user2.printLoginInfo();

        session user3 = new session(103);
        user3.printLoginInfo();
    }
}
