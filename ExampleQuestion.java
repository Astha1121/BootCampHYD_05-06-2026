package exceptionhandlingDemo;

public class ExampleQuestion {

    public static void main(String args[]) {
        System.out.println("Program starts");

        try {
            double k = 0/20;
            System.out.println("Array element: " + k);
        } 
        catch(ArithmeticException e){
        	System.out.println("Error");
        }
        finally{
        	System.out.println("Program over");
        }
    }
}