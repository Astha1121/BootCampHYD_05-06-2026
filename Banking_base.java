package inheritance;

public class Banking_base {
	double balance;

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Amount : " + amount);
    }

    public void withdraw(double amount) {
        balance -= amount;
        System.out.println("Amount : " + amount);
	}
}
