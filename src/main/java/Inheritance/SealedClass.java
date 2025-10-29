package Inheritance;

sealed class Person permits Employee {
    int id;
    String name;
    public Person(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Person{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}

final class Employee extends Person {
    String designation;
    String department;
    public Employee(int id, String name, String designation, String department) {
        super(id, name);
        this.designation = designation;
        this.department = department;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "designation='" + designation + '\'' +
                ", department='" + department + '\'' +
                ", id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}

//class Student extends Person {
//    public Student(int id, String name, String designation, String department) {
//        super(id, name);
//    }
//}

public class SealedClass {
    public static void main(String[] args) {
        Employee e = new Employee(1,"Rohit","SDE1","tech");
        System.out.println(e);
        System.out.println(Person.class.isSealed());
        System.out.println(Employee.class.isSealed());
    }
}
