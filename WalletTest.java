public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet(
                "Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet(
                "Kofi Boateng", "0209876543", "5678");

        System.out.println("Valid deposit: " + ama.deposit(8000));
        System.out.println("Invalid deposit: " + ama.deposit(-50));
        System.out.println("Wrong PIN: "
                + ama.withdraw(100, "0000"));
        System.out.println("Withdrawal: "
                + ama.withdraw(1000, "1234"));
        System.out.println("Transfer: "
                + ama.transfer(kofi, 500, "1234"));
        System.out.println("To null: "
                + ama.transfer(null, 10, "1234"));
        System.out.println("To self: "
                + ama.transfer(ama, 10, "1234"));
        System.out.println("More than balance: "
                + kofi.withdraw(900, "5678"));
        System.out.println("Over daily limit: "
                + ama.withdraw(4000, "1234"));
        System.out.println("Wrong old PIN: "
                + ama.changePin("0000", "4321"));
        System.out.println("Bad new PIN: "
                + ama.changePin("1234", "12a4"));
        System.out.println("PIN changed: "
                + ama.changePin("1234", "4321"));

        try {
            new MoMoWallet("Bad Number", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println(ama);
        System.out.println(kofi);
    }
}
