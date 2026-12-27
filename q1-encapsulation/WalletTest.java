// Name: Aurelia Kumadey
// Student ID: 22438158
// Question 1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet wallet1 = new MoMoWallet("Aurelia Ashfield Bronzy", "0242027567", "7634");

        MoMoWallet wallet2 = new MoMoWallet("Kofi Annumbra", "0559876543", "9044");

        System.out.println("Valid deposit: " + wallet1.deposit(10000));

        System.out.println("Invalid deposit: " + wallet1.deposit(-100));

        System.out.println("Wrong PIN withdrawal:" + wallet1.withdraw(500, "6767"));

        System.out.println("Successful withdrawal:" + wallet1.withdraw(1000, "7634"));

        System.out.println("Successful transfer: " + wallet1.transfer(wallet2, 1000, "7634"));

        System.out.println("Insufficient balance: " + wallet1.withdraw(9000, "7634"));

        System.out.println("Daily limit exceeded:" + wallet1.withdraw(3500, "7634"));

        System.out.println("PIN changed: " + wallet1.changePin("7634", "4321"));

        try {
            new MoMoWallet("Yazi Boateng", "1987654320", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone number!");
        }
        System.out.println("\nFinal Wallet Details:");
        System.out.println(wallet1);
        System.out.println(wallet2);

    }
}
