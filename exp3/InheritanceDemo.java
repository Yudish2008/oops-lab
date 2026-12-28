// Exp 3: Inheritance
class Employee {
    String name; double basic;
    Employee(String n, double b) { name = n; basic = b; }
    double salary() { return basic; }
}

class Manager extends Employee {
    double bonus;
    Manager(String n, double b, double bonus) { super(n, b); this.bonus = bonus; }
    @Override double salary() { return super.salary() + bonus; }
}

public class InheritanceDemo {
    public static void main(String[] args) {
        System.out.println("Name: Yudish R | Reg No: 2117250020529");
        System.out.println("Exp 3: Inheritance\n");
        Employee e = new Employee("Kumar", 30000);
        Manager m = new Manager("Priya", 50000, 15000);
        System.out.println(e.name + " salary: " + e.salary());
        System.out.println(m.name + " salary: " + m.salary());
    }
}
