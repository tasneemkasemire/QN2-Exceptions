public class Main {
    public static void main(String[] args) {
        // Part (a)
        System.out.println("=== Part (a) Mystery ===");
        System.out.println(MysteryDemo.mystery());

        // Part (b)
        System.out.println("=== Part (b) Risky ===");
        System.out.println("risky(0) returns: " + RiskyDemo.risky(0));
        System.out.println("risky(2) returns: " + RiskyDemo.risky(2));

        // Part (c)
        System.out.println("=== Part (c) Account ===");
        Account acc = new Account(100);
        try {
            acc.withdraw(50);
            acc.withdraw(200);
        } catch (InsufficientFundsException e) {
            System.out.println("Exception: " + e.getMessage());
        }

        // Part (d)
        System.out.println("=== Part (d) File Reader ===");
        FileReaderDemo.readFile();
    }
}

