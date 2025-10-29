class Student {
    // instance variables -> defined at class level
    // and can be accessed by any method or code block(if-else, switch-case, for, while)
    int id;
    String name;
    double marks;
    public void display() {
        System.out.println("The Student attributes are : " + id + " " + name + " " + marks);
    }
}

public class ClassAndObject {
    public static void main(String[] args) {
        // local variable don't have default values
        Student s = new Student();
        s.id = 10;
        s.name = "Ajay";
        s.marks = 87.5;
        s.display();
    }
}
