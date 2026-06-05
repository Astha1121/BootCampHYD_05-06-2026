package inheritance;

public class Banking_Child extends Banking_base {
	public void display() {
        System.out.println(balance);
    }

    public void branchName() {
        System.out.println("HDFC Hyderabad");
		
	}
	public static void main(String[] args) {
		Banking_Child obj = new Banking_Child();
		obj.display();
		obj.branchName();
		obj.deposit(20000);
		obj.withdraw(4);
		System.out.println("============");
		Banking_base a = new Banking_base();
		a.deposit(4);
		a.withdraw(5000);
		System.out.println("=============");
	}
}
