package interfaceinjava;

interface Banking_Interface {
	public void deposit();

}
interface BankingInterface {
	public void withdraw();

}
class DemoClass implements Banking_Interface, BankingInterface {
		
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