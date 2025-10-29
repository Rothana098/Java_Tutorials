import java.util.Objects;

public class JavaBean {
    public static void main(String[] args) {
        Person p1 = new Person(1, "Rohit",21,50000.00);
        System.out.println(p1);
        Person p2 = new Person(2, "Sehil",27,50000.00);
        Person p3 = new Person(1, "Rohit",21,50000.00);
        System.out.println(p1.equals(p2));
        System.out.println(p1.equals(p3));
        System.out.println(p1.id());
    }
}

record Person(int id, String name, int age, double salary) {

}

/*
class Person {
    private final int id;
    private final String name;
    private final int age;
    private final double salary;
//    public Person() {}
    public Person(int id, String name, int age, double salary) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

//    public void setId(int id) {
//        this.id = id;
//    }

    public String getName() {
        return name;
    }

//    public void setName(String name) {
//        this.name = name;
//    }

    public int getAge() {
        return age;
    }

//    public void setAge(int age) {
//        this.age = age;
//    }

    public double getSalary() {
        return salary;
    }

//    public void setSalary(double salary) {
//        this.salary = salary;
//    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return id == person.id && age == person.age && Double.compare(salary, person.salary) == 0 && Objects.equals(name, person.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, age, salary);
    }

    @Override
    public String toString() {
        return "Person{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", salary=" + salary +
                '}';
    }
}
 */