// Exp 5: Abstract Classes and Interfaces
interface Payable { double pay(); }

abstract class Account implements Payable {
    String holder;
    Account(String h) { holder = h; }
    abstract String kind();
    void show() { System.out.println(kind() + " of " + holder + " -> " + pay()); }
}

class Savings extends Account {
    double balance;
    Savings(String h, double b) { super(h); balance = b; }
    String kind() { return "Savings"; }
    public double pay() { return balance * 0.04; } // yearly interest
}

class Current extends Account {
    double balance;
    Current(String h, double b) { super(h); balance = b; }
    String kind() { return "Current"; }
    public double pay() { return 0; }
}

public class InterfaceDemo {
    public static void main(String[] args) {
        System.out.println("Name: Yudish R | Reg No: 2117250020529");
        System.out.println("Exp 5: Abstract Class and Interface\n");
        new Savings("Ravi", 10000).show();
        new Current("Sana", 25000).show();
    }
}
