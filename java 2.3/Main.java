import java.util.*;
import java.util.stream.*;

class Employee {
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public String toString() {
        return id + " " + name + " " + salary;
    }
}

class Student {
    int id;
    String name;
    double marks;

    Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public String toString() {
        return id + " " + name + " " + marks;
    }
}

class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String toString() {
        return id + " " + name + " " + price;
    }
}

public class Main {
    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee(1, "John", 30000),
                new Employee(2, "Alice", 50000),
                new Employee(3, "Bob", 40000)
        );
        List<Employee> sortedEmployees = employees.stream()
                .sorted((e1, e2) -> Double.compare(e1.salary, e2.salary))
                .collect(Collectors.toList());
        System.out.println("Sorted Employees:");
        sortedEmployees.forEach(System.out::println);

        List<Student> students = Arrays.asList(
                new Student(1, "Rahul", 85),
                new Student(2, "Priya", 72),
                new Student(3, "Ankit", 91),
                new Student(4, "Sara", 64)
        );
        List<Student> filteredSortedStudents = students.stream()
                .filter(s -> s.marks > 75)
                .sorted((s1, s2) -> Double.compare(s2.marks, s1.marks))
                .collect(Collectors.toList());
        System.out.println("Filtered and Sorted Students:");
        filteredSortedStudents.forEach(System.out::println);

        List<Product> products = Arrays.asList(
                new Product(1, "Laptop", 75000),
                new Product(2, "Phone", 30000),
                new Product(3, "Tablet", 20000),
                new Product(4, "Headphones", 5000)
        );
        List<Product> expensiveProducts = products.stream()
                .filter(p -> p.price > 20000)
                .collect(Collectors.toList());
        System.out.println("Expensive Products:");
        expensiveProducts.forEach(System.out::println);

        double totalPrice = products.stream()
                .map(p -> p.price)
                .reduce(0.0, Double::sum);
        System.out.println("Total Price: " + totalPrice);

        Optional<Product> maxPriceProduct = products.stream()
                .max(Comparator.comparingDouble(p -> p.price));
        System.out.println("Most Expensive Product: " + maxPriceProduct.orElse(null));
    }
}
