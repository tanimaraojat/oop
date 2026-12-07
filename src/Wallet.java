public class Wallet {

    private double balance;
    private final int id;
    private static int counter = 1;
    private String lastWithdrawMode = "None";

    public Wallet() {
        this.balance = 0;
        this.id = counter++;
    }

    public Wallet(double balance) {
        this.balance = balance;
        this.id = counter++;
    }

    void deposit(double amount) {
        this.balance += amount;
    }

    void withdraw(double amount) {
        this.balance -= amount;
        this.lastWithdrawMode = "Normal";
    }

    void withdraw(double amount, String mode) {
        this.balance -= amount;
        this.lastWithdrawMode = mode;
    }

    void display() {
        System.out.println("Wallet ID: " + id);
        System.out.println("Balance: " + balance);
        System.out.println("Last withdrawal mode: " + lastWithdrawMode);
        System.out.println();
    }

    static void addBonus(Wallet wallet, double amount) {
        wallet.deposit(amount);
    }

    static void swap(Wallet w1, Wallet w2) {
        Wallet temp = w1;
        w1 = w2;
        w2 = temp;
    }

    public static void main(String[] args) {
        Wallet wallet1 = new Wallet();
        Wallet wallet2 = new Wallet(1000);

        wallet1.deposit(500);
        wallet1.withdraw(100);

        wallet2.withdraw(200, "ATM");

        addBonus(wallet2, 300);

        wallet1.display();
        wallet2.display();

        swap(wallet1, wallet2);

        System.out.println("After swapping references:");
        wallet1.display();
        wallet2.display();
    }
}