// Exp 1: Classes and Objects
public class Student {
    private String name;
    private int marks;

    void setDetails(String n, int m) { name = n; marks = m; }
    void display() { System.out.println(name + " scored " + marks); }

    public static void main(String[] args) {
        System.out.println("Name: Yudish R | Reg No: 2117250020529");
        System.out.println("Exp 1: Classes and Objects\n");
        Student s1 = new Student();
        Student s2 = new Student();
        s1.setDetails("Arun", 88);
        s2.setDetails("Meena", 92);
        s1.display();
        s2.display();
    }
}
