// Name: Hafiz Abdul Rahman | Student ID: 22478400 | Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0559876543", "4321");

        System.out.println("Valid deposit of 8000: " + ama.deposit(8000));
        System.out.println("Invalid deposit of -50: " + ama.deposit(-50));
        System.out.println("Withdraw 100 with wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("Withdraw 500: " + ama.withdraw(500, "1234"));
        System.out.println("Transfer 300 to Kofi: " + ama.transfer(kofi, 300, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 10, "1234"));
        System.out.println("Transfer to same wallet: " + ama.transfer(ama, 10, "1234"));
        System.out.println("Kofi withdraws 1000 (more than balance): " + kofi.withdraw(1000, "4321"));
        System.out.println("Withdraw 4500 (breaks daily limit): " + ama.withdraw(4500, "1234"));
        System.out.println("Change PIN with wrong old PIN: " + ama.changePin("0000", "5678"));
        System.out.println("Change PIN to 12 (too short): " + ama.changePin("1234", "12"));
        System.out.println("Change PIN to 5678: " + ama.changePin("1234", "5678"));
        System.out.println("Withdraw 50 with old PIN: " + ama.withdraw(50, "1234"));
        System.out.println("Withdraw 50 with new PIN: " + ama.withdraw(50, "5678"));

        try {
            new MoMoWallet("Bad Phone", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Bad PIN", "0201112223", "12a4");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid PIN caught: " + e.getMessage());
        }

        System.out.println("Ama's transactions: " + ama.getTransactionCount());
        System.out.println("Kofi's transactions: " + kofi.getTransactionCount());
        System.out.println(ama);
        System.out.println(kofi);
    }
}
