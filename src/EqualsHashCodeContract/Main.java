package EqualsHashCodeContract;

public class Main {
    public static void main(String[] args) {
        Employee e1  = new Employee(1,"Paurav");
        Employee e2 = new Employee(1,"Paurav");
        System.out.println("Shallow Comparison: "+(e1==e2));
        System.out.println("Deep Comparison: "+(e1.equals(e2)));
        System.out.println("hashCode e1 : "+e1.hashCode());
        System.out.println("hashCode e2 : "+e2.hashCode());
    }
}
