// Exp 6: Exception Handling
class InsufficientFundsException extends Exception {
    InsufficientFundsException(String msg) { super(msg); }
}

public class ExceptionDemo {
    static double balance = 1000;

    static void withdraw(double amt) throws InsufficientFundsException {
        if (amt > balance) throw new InsufficientFundsException("Insufficient balance for " + amt);
        balance -= amt;
    }

    public static void main(String[] args) {
        System.out.println("Name: Yudish R | Reg No: 2117250020529");
        System.out.println("Exp 6: Exception Handling\n");
        try {
            int[] a = new int[3];
            a[5] = 10;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            System.out.println(10 / 0);
        } catch (ArithmeticException e) {
            System.out.println("Caught: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed");
        }
        try {
            withdraw(400);
            System.out.println("Balance: " + balance);
            withdraw(900);
        } catch (InsufficientFundsException e) {
            System.out.println("Custom exception: " + e.getMessage());
        }
    }
}
